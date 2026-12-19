package com.oritong.applied_wheelistics.entity;

public final class RideRules {
    private RideRules() {
    }

    public static int cards(int count) {
        return Math.max(0, Math.min(4, count));
    }

    public static double speed(boolean cable, int count) {
        return (cable ? 0.8 : 5.612 / 20.0) * (1.0 + cards(count) * 0.2);
    }

    public static boolean eject(double speed, double threshold) {
        return speed > 0 && speed >= threshold;
    }

    public static float landingHealth(float health, double speed) {
        return Math.min(health, Math.max(1.0F, health - (float) Math.ceil(speed * 5.0)));
    }

    public static int nextMode(int mode) {
        return (mode + 1) % 3;
    }
}
