package com.oritong.applied_wheelistics.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.oritong.applied_wheelistics.AppliedWheelistics;
import com.oritong.applied_wheelistics.entity.WheelchairEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.util.Mth;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

import java.util.Map;
import java.util.WeakHashMap;

final class WheelchairRenderer extends GeoEntityRenderer<WheelchairEntity> {
    record Bounce(float height, float spin, float x, float y, float z) {
    }

    static final Map<WheelchairEntity, Bounce> SAMPLES = new WeakHashMap<>();

    WheelchairRenderer(EntityRendererProvider.Context context) {
        super(context, new DefaultedEntityGeoModel<>(AppliedWheelistics.id("wheelchair")));
        shadowRadius = 0.45f;
    }

    static float angle(WheelchairEntity chair, float partial) {
        return 180 - Mth.rotLerp(partial, chair.yRotO, chair.getYRot());
    }

    @Override
    public void render(WheelchairEntity chair, float yaw, float partial, PoseStack pose,
                       MultiBufferSource buffers, int light) {
        pose.pushPose();
        float angle = angle(chair, partial);
        pose.mulPose(Axis.YP.rotationDegrees(angle));
        pose.mulPose(Axis.XP.rotationDegrees(chair.tilt(partial)));
        pose.mulPose(Axis.YP.rotationDegrees(-angle));
        super.render(chair, yaw, partial, pose, buffers, light);
        pose.popPose();
        // Read this instance's evaluated bone before another entity uses the shared model.
        if (chair.mode() != 0) {
            getGeoModel().getBone("wheelchair").ifPresent(b ->
                SAMPLES.put(chair, new Bounce(b.getPosY() / 16, b.getRotY(), b.getScaleX(), b.getScaleY(), b.getScaleZ())));
        } else {
            SAMPLES.remove(chair);
        }
    }
}
