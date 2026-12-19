package com.oritong.applied_wheelistics.client;

import com.mojang.math.Axis;
import com.oritong.applied_wheelistics.AppliedWheelistics;
import com.oritong.applied_wheelistics.config.WheelchairConfig;
import com.oritong.applied_wheelistics.entity.WheelchairEntity;
import com.oritong.applied_wheelistics.network.ModNetwork;
import com.oritong.applied_wheelistics.registry.ModRegistries;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.*;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = AppliedWheelistics.ID, dist = Dist.CLIENT)
public final class WheelisticsClient {
    private boolean jumpDown;

    public WheelisticsClient(IEventBus bus) {
        bus.addListener((EntityRenderersEvent.RegisterRenderers event) ->
            event.registerEntityRenderer(ModRegistries.CHAIR.get(), WheelchairRenderer::new));
        bus.addListener((RegisterMenuScreensEvent event) ->
            event.register(ModRegistries.MENU.get(), WheelchairScreen::new));
        NeoForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent public void clientTick(ClientTickEvent.Post event) {
        var mc = Minecraft.getInstance();
        boolean down = mc.screen == null && mc.options.keyJump.isDown();
        if (down && !jumpDown && mc.player != null && mc.player.getVehicle() instanceof WheelchairEntity)
            ModNetwork.send(-1);
        jumpDown = down;
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void before(RenderPlayerEvent.Pre event) {
        if (!(event.getEntity().getVehicle() instanceof WheelchairEntity chair)) return;
        var pose = event.getPoseStack();
        pose.pushPose();
        float partial = event.getPartialTick();
        float angle = WheelchairRenderer.angle(chair, partial);
        var player = event.getEntity();
        double dx = chair.getX() - player.getX();
        double dy = chair.getY() - player.getY();
        double dz = chair.getZ() - player.getZ();
        pose.translate(dx, dy, dz);
        pose.mulPose(Axis.YP.rotationDegrees(angle));
        if (WheelchairConfig.INSTANCE.get().rotatePlayerOnVerticalCable)
            pose.mulPose(Axis.XP.rotationDegrees(chair.tilt(partial)));
        var sample = WheelchairRenderer.SAMPLES.get(chair);
        if (chair.mode() != 0 && sample != null) {
            pose.translate(0, sample.height(), 0);
            pose.mulPose(Axis.YP.rotation(sample.spin()));
            pose.scale(sample.x(), sample.y(), sample.z());
        }
        pose.mulPose(Axis.YP.rotationDegrees(-angle));
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void after(RenderPlayerEvent.Post event) {
        if (event.getEntity().getVehicle() instanceof WheelchairEntity) event.getPoseStack().popPose();
    }
}
