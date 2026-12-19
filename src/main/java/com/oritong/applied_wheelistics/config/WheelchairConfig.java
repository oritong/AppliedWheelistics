package com.oritong.applied_wheelistics.config;

import com.oritong.chocomocha_core.api.config.JsonConfig;
import com.oritong.chocomocha_core.api.platform.ChocoPlatform;

public final class WheelchairConfig {
    public static final JsonConfig<WheelchairConfig> INSTANCE = new JsonConfig<>(
        ChocoPlatform.services().configDir().resolve("applied_wheelistics.json"),
        WheelchairConfig.class,
        WheelchairConfig::new
    );

    public boolean rotatePlayerOnVerticalCable = true;
    public double cableEnergyPerTick = 0.5;
    public double ejectionSpeedThreshold = 0.55;

    public double cost() {
        return Double.isFinite(cableEnergyPerTick) ? Math.max(0, cableEnergyPerTick) : 0.5;
    }

    public double threshold() {
        return Double.isFinite(ejectionSpeedThreshold) ? Math.max(0, ejectionSpeedThreshold) : 0.55;
    }
}
