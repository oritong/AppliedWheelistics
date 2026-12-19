package com.oritong.applied_wheelistics.entity;

import com.oritong.applied_wheelistics.config.WheelchairConfig;
import com.oritong.applied_wheelistics.item.WheelchairItem;
import com.oritong.applied_wheelistics.menu.WheelchairMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HasCustomInventoryScreen;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.NetworkHooks;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public final class WheelchairEntity extends Entity implements GeoEntity, HasCustomInventoryScreen {
    private static final EntityDataAccessor<Integer> MODE = SynchedEntityData.defineId(WheelchairEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> VERTICAL = SynchedEntityData.defineId(WheelchairEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<String> MOTION = SynchedEntityData.defineId(WheelchairEntity.class, EntityDataSerializers.STRING);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public final SimpleContainer cards = new SimpleContainer(4) {
        @Override
        public int getMaxStackSize() {
            return 1;
        }
    };

    private CableNavigationHelper route;
    private Vec3 travel = Vec3.ZERO;
    private int cooldown;
    private int hits;
    private int lastHit = -10;
    private int installed;
    private float oldTilt;
    private float tilt;

    public WheelchairEntity(EntityType<? extends WheelchairEntity> type, Level level) {
        super(type, level);
        cards.addListener(container -> {
            int count = cardCount();
            if (count > installed && !level.isClientSide && isAddedToWorld()) {
                triggerAnim("drive", "upgrade_install");
            }
            installed = count;
        });
    }

    @Override
    protected void defineSynchedData() {
        this.entityData.define(MODE, 0);
        this.entityData.define(VERTICAL, false);
        this.entityData.define(MOTION, "idle");
    }

    public int mode() {
        return entityData.get(MODE);
    }

    public void cycleMode() {
        entityData.set(MODE, RideRules.nextMode(mode()));
    }

    public float tilt(float partial) {
        return Mth.lerp(partial, oldTilt, tilt);
    }

    void setVertical(boolean vertical) {
        entityData.set(VERTICAL, vertical);
    }

    @Override
    public boolean isPickable() {
        return isAlive();
    }

    @Override
    public double getPassengersRidingOffset() {
        return 0.6D;
    }

    public int cardCount() {
        int n = 0;
        for (int i = 0; i < 4; i++) {
            if (WheelchairItem.isCard(cards.getItem(i))) {
                n++;
            }
        }
        return n;
    }

    public void loadCards(int count) {
        for (int i = 0; i < 4; i++) {
            cards.setItem(i, i < RideRules.cards(count)
                ? new ItemStack(BuiltInRegistries.ITEM.get(WheelchairItem.CARD))
                : ItemStack.EMPTY);
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {
        tag.putInt("Cards", cardCount());
        tag.putInt("Mode", mode());
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {
        loadCards(tag.getInt("Cards"));
        entityData.set(MODE, Mth.clamp(tag.getInt("Mode"), 0, 2));
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand) {
        var stack = player.getItemInHand(hand);
        if (player.isSecondaryUseActive()) {
            if (!WheelchairItem.isCard(stack)) {
                return InteractionResult.PASS;
            }
            for (int i = 0; i < 4; i++) {
                if (!cards.getItem(i).isEmpty()) {
                    continue;
                }
                if (!level().isClientSide) {
                    cards.setItem(i, stack.copyWithCount(1));
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                }
                return InteractionResult.sidedSuccess(level().isClientSide);
            }
            return InteractionResult.FAIL;
        }
        if (isVehicle()) {
            return InteractionResult.PASS;
        }
        if (!level().isClientSide && player.startRiding(this)) {
            triggerAnim("drive", "sit_enter");
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public void openCustomInventoryScreen(Player player) {
        if (player instanceof ServerPlayer server && player.getVehicle() == this) {
            NetworkHooks.openScreen(
                server,
                new SimpleMenuProvider((id, inv, p) -> new WheelchairMenu(id, inv, this), getDisplayName()),
                buf -> buf.writeVarInt(getId())
            );
        }
    }

    @Override
    protected void removePassenger(Entity rider) {
        super.removePassenger(rider);
        if (!level().isClientSide && !isRemoved()) {
            detach(false);
            triggerAnim("drive", "sit_exit");
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isRemoved() || isInvulnerableTo(source)) {
            return false;
        }
        if (!(source.getDirectEntity() instanceof Player player)) {
            if (source.is(DamageTypes.FELL_OUT_OF_WORLD)) {
                discard();
            }
            return false;
        }
        if (level().isClientSide || tickCount - lastHit < 5) {
            return true;
        }
        if (tickCount - lastHit > 60) {
            hits = 0;
        }
        lastHit = tickCount;
        if (++hits < 3) {
            triggerAnim("drive", "hit_wobble");
        } else {
            var packed = WheelchairItem.packed(cardCount());
            ejectPassengers();
            discard();
            if (!player.addItem(packed)) {
                player.drop(packed, false);
            }
        }
        return true;
    }

    private void detach(boolean animate) {
        if (route == null) {
            return;
        }
        route = null;
        cooldown = 12;
        setVertical(false);
        travel = Vec3.ZERO;
        setDeltaMovement(Vec3.ZERO);
        if (animate) {
            triggerAnim("drive", "cable_detach");
        }
    }

    public void jumpOffCable() {
        if (route == null) {
            return;
        }
        Vec3 jump = travel.multiply(0.55, 0, 0.55).add(0, 0.52, 0);
        detach(true);
        setDeltaMovement(jump);
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) {
            oldTilt = tilt;
            tilt = Mth.approach(tilt, entityData.get(VERTICAL) ? 90 : 0, 15);
            return;
        }
        if (cooldown > 0) {
            cooldown--;
        }
        var rider = getFirstPassenger() instanceof ServerPlayer player ? player : null;
        if (rider == null) {
            detach(false);
        }
        double forward = rider == null ? 0 : rider.zza;
        double left = rider == null ? 0 : rider.xxa;
        boolean moving = Math.abs(forward) + Math.abs(left) > 0.01;
        float yaw = rider == null ? getYRot() : rider.getYRot();
        Vec3 wish = new Vec3(left, 0, forward).normalize().yRot(-yaw * Mth.DEG_TO_RAD);
        if (rider != null && cooldown == 0 && route == null) {
            route = CableNavigationHelper.attach(this);
            if (route != null) {
                triggerAnim("drive", "cable_attach");
            }
        }
        if (route != null) {
            fallDistance = 0;
            setDeltaMovement(Vec3.ZERO);
            var config = WheelchairConfig.INSTANCE.get();
            if (!route.charge(level(), moving ? config.cost() : 0)) {
                Vec3 last = travel;
                detach(false);
                if (RideRules.eject(last.length(), config.threshold())) {
                    PowerCutEjectionTracker.launch(rider, last);
                    triggerAnim("drive", "emergency_brake");
                } else {
                    triggerAnim("drive", "cable_detach");
                }
                entityData.set(MOTION, "sit_idle");
                return;
            }
            wish = wish.add(0, -Math.sin(rider.getXRot() * Mth.DEG_TO_RAD) * forward, 0);
            travel = moving ? route.advance(this, wish, forward < 0, RideRules.speed(true, cardCount())) : Vec3.ZERO;
            entityData.set(MOTION, entityData.get(VERTICAL)
                ? travel.y == 0 ? "cable_climb_idle" : travel.y > 0 ? "cable_climb_up" : "cable_climb_down"
                : travel.lengthSqr() > 0 ? "cable_ride" : "sit_idle");
            return;
        }
        setYRot(yaw);
        Vec3 delta = getDeltaMovement();
        Vec3 drive = cooldown > 0 && !onGround()
            ? delta.multiply(0.94, 0, 0.94)
            : wish.scale(RideRules.speed(false, cardCount()));
        setDeltaMovement(drive.add(0, Math.max(-3.92, (delta.y - 0.08) * 0.98), 0));
        move(MoverType.SELF, getDeltaMovement());
        if (verticalCollision) {
            setDeltaMovement(getDeltaMovement().multiply(1, 0, 1));
        }
        entityData.set(MOTION, rider == null ? "idle" : !moving ? "sit_idle" :
            left > 0 ? "turn_left" : left < 0 ? "turn_right" : forward < 0 ? "ride_reverse" : "ride");
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar registrar) {
        var drive = new AnimationController<WheelchairEntity>(this, "drive", 2, state -> {
            String animation = switch (mode()) {
                case 1 -> "bangyou_bounce";
                case 2 -> "bangyou_bounce_spin";
                default -> entityData.get(MOTION);
            };
            return state.setAndContinue(RawAnimation.begin().thenLoop(animation));
        });
        for (String name : new String[]{
            "sit_enter", "sit_exit", "cable_attach", "cable_detach",
            "hit_wobble", "upgrade_install", "emergency_brake"
        }) {
            drive.triggerableAnim(name, RawAnimation.begin().thenPlay(name));
        }
        registrar.add(drive);
    }
}
