package com.oritong.applied_wheelistics.client;

import com.oritong.applied_wheelistics.AppliedWheelistics;
import com.oritong.applied_wheelistics.item.WheelchairItem;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public final class WheelchairItemRenderer extends GeoItemRenderer<WheelchairItem> {
    private static final ResourceLocation MODEL = AppliedWheelistics.id("geo/entity/wheelchair.geo.json");
    private static final ResourceLocation TEXTURE = AppliedWheelistics.id("textures/entity/wheelchair.png");
    private static final ResourceLocation ANIMATION = AppliedWheelistics.id("animations/entity/wheelchair.animation.json");

    public WheelchairItemRenderer() {
        super(new GeoModel<>() {
            @Override
            public ResourceLocation getModelResource(WheelchairItem animatable) {
                return MODEL;
            }

            @Override
            public ResourceLocation getTextureResource(WheelchairItem animatable) {
                return TEXTURE;
            }

            @Override
            public ResourceLocation getAnimationResource(WheelchairItem animatable) {
                return ANIMATION;
            }
        });
    }
}
