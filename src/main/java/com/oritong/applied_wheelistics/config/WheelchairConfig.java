package com.oritong.applied_wheelistics.config;

import com.oritong.chocomocha_core.api.config.JsonConfig;
import com.oritong.chocomocha_core.platform.neoforge.NeoForgeCoreBootstrap;
import net.neoforged.fml.config.ModConfig;
import java.nio.file.Path;

public final class WheelchairConfig {
    public static final JsonConfig<WheelchairConfig> INSTANCE;
    static {
        var directory = NeoForgeCoreBootstrap.modContainer("applied_wheelistics")
            .orElseThrow().getModInfo().getModId();
        var gameConfig = net.neoforged.fml.loading.FMLPaths.CONFIGDIR.get();
        INSTANCE = new JsonConfig<>(gameConfig.resolve(directory + ".json"),
            WheelchairConfig.class, WheelchairConfig::new);
    }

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
