package com.oritong.applied_wheelistics.entity;

import java.util.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingFallEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class PowerCutEjectionTracker {
    private record Flight(double speed, Pose previous, int launched) {}
    private static final Map<ServerPlayer, Flight> ACTIVE = new WeakHashMap<>();

    static void launch(ServerPlayer player, Vec3 velocity) {
        player.stopRiding();
        var impulse = velocity.scale(1.35).add(0, 0.5, 0);
        ACTIVE.put(player, new Flight(impulse.length(), player.getForcedPose(), player.tickCount));
        player.setForcedPose(Pose.SWIMMING);
        player.setPose(Pose.SWIMMING);
        player.setOnGround(false);
        player.setDeltaMovement(impulse);
        player.hurtMarked = true;
        player.fallDistance = 0;
    }

    @SubscribeEvent public void onFall(LivingFallEvent event) {
        if (event.getEntity() instanceof ServerPlayer player && ACTIVE.containsKey(player))
            event.setCanceled(true);
    }

    @SubscribeEvent public void afterTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        Flight flight = ACTIVE.get(player);
        if (flight == null) return;
        player.fallDistance = 0;
        boolean landed = player.onGround() && player.tickCount > flight.launched;
        if (!player.isAlive() || player.isPassenger() || player.isInWaterOrBubble() ||
            landed || player.getAbilities().flying) {
            restore(player);
            if (landed && player.isAlive() && !player.getAbilities().invulnerable)
                player.setHealth(RideRules.landingHealth(player.getHealth(), flight.speed));
        } else {
            player.setForcedPose(Pose.SWIMMING);
        }
    }

    private static void restore(ServerPlayer player) {
        Flight flight = ACTIVE.remove(player);
        if (flight != null && player.getForcedPose() == Pose.SWIMMING) player.setForcedPose(flight.previous);
    }

    @SubscribeEvent public void logout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) restore(player);
    }

    @SubscribeEvent public void changeLevel(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) restore(player);
    }
}
