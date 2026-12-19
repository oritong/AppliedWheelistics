package com.oritong.applied_wheelistics.client;

import com.mojang.math.Axis;
import com.oritong.applied_wheelistics.AppliedWheelistics;
import com.oritong.applied_wheelistics.config.WheelchairConfig;
import com.oritong.applied_wheelistics.entity.WheelchairEntity;
import com.oritong.applied_wheelistics.network.ModNetwork;
import com.oritong.applied_wheelistics.registry.ModRegistries;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public final class WheelisticsClient {
    private static boolean jumpDown;

    private WheelisticsClient() {
    }

    @Mod.EventBusSubscriber(modid = AppliedWheelistics.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class ModEvents {
        private ModEvents() {
        }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(ModRegistries.CHAIR.get(), WheelchairRenderer::new);
        }

        @SubscribeEvent
        public static void clientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> MenuScreens.register(ModRegistries.MENU.get(), WheelchairScreen::new));
        }
    }

    @Mod.EventBusSubscriber(modid = AppliedWheelistics.ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    public static final class ForgeEvents {
        private ForgeEvents() {
        }

        @SubscribeEvent
        public static void clientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) {
                return;
            }
            var mc = Minecraft.getInstance();
            boolean down = mc.screen == null && mc.options.keyJump.isDown();
            if (down && !jumpDown && mc.player != null && mc.player.getVehicle() instanceof WheelchairEntity) {
                ModNetwork.send(-1);
            }
            jumpDown = down;
        }

        @SubscribeEvent(priority = EventPriority.LOWEST)
        public static void before(RenderPlayerEvent.Pre event) {
            if (!(event.getEntity().getVehicle() instanceof WheelchairEntity chair)) {
                return;
            }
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
            if (WheelchairConfig.INSTANCE.get().rotatePlayerOnVerticalCable) {
                pose.mulPose(Axis.XP.rotationDegrees(chair.tilt(partial)));
            }
            var sample = WheelchairRenderer.SAMPLES.get(chair);
            if (chair.mode() != 0 && sample != null) {
                pose.translate(0, sample.height(), 0);
                pose.mulPose(Axis.YP.rotation(sample.spin()));
                pose.scale(sample.x(), sample.y(), sample.z());
            }
            pose.mulPose(Axis.YP.rotationDegrees(-angle));
        }

        @SubscribeEvent(priority = EventPriority.HIGHEST)
        public static void after(RenderPlayerEvent.Post event) {
            if (event.getEntity().getVehicle() instanceof WheelchairEntity) {
                event.getPoseStack().popPose();
            }
        }
    }
}
