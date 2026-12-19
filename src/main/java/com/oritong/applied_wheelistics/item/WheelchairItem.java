package com.oritong.applied_wheelistics.item;

import com.oritong.applied_wheelistics.client.WheelchairItemRenderer;
import com.oritong.applied_wheelistics.entity.RideRules;
import com.oritong.applied_wheelistics.registry.ModRegistries;
import com.oritong.chocomocha_core.api.client.TooltipBuilder;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.List;
import java.util.function.Consumer;

public final class WheelchairItem extends Item implements GeoItem {
    public static final ResourceLocation CARD = new ResourceLocation("ae2", "speed_card");
    private static final String CARDS_TAG = "Cards";
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public WheelchairItem() {
        super(new Properties().stacksTo(1));
    }

    public static boolean isCard(ItemStack stack) {
        return !stack.isEmpty() && stack.is(BuiltInRegistries.ITEM.get(CARD));
    }

    public static ItemStack packed(int count) {
        ItemStack stack = new ItemStack(ModRegistries.ITEM.get());
        stack.getOrCreateTag().putInt(CARDS_TAG, RideRules.cards(count));
        return stack;
    }

    private static int count(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? 0 : RideRules.cards(tag.getInt(CARDS_TAG));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        var player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }
        var chair = ModRegistries.CHAIR.get().create(level);
        if (chair == null) {
            return InteractionResult.FAIL;
        }
        Vec3 pos = context.getClickLocation().relative(context.getClickedFace(), 0.01);
        chair.moveTo(pos.x, pos.y, pos.z, player.getYRot(), 0.0F);
        if (!level.noCollision(chair) || !level.getEntities(chair, chair.getBoundingBox(), e -> e.isPickable()).isEmpty()) {
            return InteractionResult.FAIL;
        }
        if (!level.isClientSide) {
            chair.loadCards(count(context.getItemInHand()));
            if (!level.addFreshEntity(chair)) {
                return InteractionResult.FAIL;
            }
            if (!player.getAbilities().instabuild) {
                context.getItemInHand().shrink(1);
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> lines, TooltipFlag flag) {
        new TooltipBuilder()
            .translatable("tooltip.applied_wheelistics.cards", count(stack))
            .translatable("tooltip.applied_wheelistics.controls")
            .appendTo(lines);
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            private WheelchairItemRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (this.renderer == null) {
                    this.renderer = new WheelchairItemRenderer();
                }
                return this.renderer;
            }
        });
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        // Static 3D item preview reuses the base wheelchair pose directly.
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
