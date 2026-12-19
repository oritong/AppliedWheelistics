package com.oritong.applied_wheelistics.item;

import com.oritong.applied_wheelistics.client.WheelchairItemRenderer;
import com.oritong.applied_wheelistics.entity.RideRules;
import com.oritong.applied_wheelistics.registry.ModRegistries;
import com.oritong.chocomocha_core.api.client.TooltipBuilder;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

public final class WheelchairItem extends Item implements GeoItem {
    public static final ResourceLocation CARD = ResourceLocation.parse("ae2:speed_card");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public WheelchairItem() {
        super(new Properties().stacksTo(1));
    }

    public static boolean isCard(ItemStack stack) {
        return stack.is(BuiltInRegistries.ITEM.get(CARD));
    }

    public static ItemStack packed(int count) {
        ItemStack stack = new ItemStack(ModRegistries.ITEM.get());
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt("Cards", RideRules.cards(count)));
        return stack;
    }

    private static int count(ItemStack stack) {
        return RideRules.cards(stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag().getInt("Cards"));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        var player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        var chair = ModRegistries.CHAIR.get().create(level);
        if (chair == null) return InteractionResult.FAIL;
        var pos = context.getClickLocation().relative(context.getClickedFace(), 0.01);
        chair.moveTo(pos.x, pos.y, pos.z, player.getYRot(), 0);
        if (!level.noCollision(chair) || !level.getEntities(chair, chair.getBoundingBox(), e -> e.isPickable()).isEmpty())
            return InteractionResult.FAIL;
        if (!level.isClientSide) {
            chair.loadCards(count(context.getItemInHand()));
            if (!level.addFreshEntity(chair)) return InteractionResult.FAIL;
            context.getItemInHand().consume(1, player);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        new TooltipBuilder().translatable("tooltip.applied_wheelistics.cards", count(stack))
            .translatable("tooltip.applied_wheelistics.controls").appendTo(lines);
    }

    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private WheelchairItemRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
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
