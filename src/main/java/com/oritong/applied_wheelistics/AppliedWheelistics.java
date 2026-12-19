package com.oritong.applied_wheelistics;

import com.oritong.applied_wheelistics.config.WheelchairConfig;
import com.oritong.applied_wheelistics.entity.PowerCutEjectionTracker;
import com.oritong.applied_wheelistics.network.ModNetwork;
import com.oritong.applied_wheelistics.registry.ModRegistries;
import com.oritong.chocomocha_core.platform.neoforge.NeoForgeCoreBootstrap;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(AppliedWheelistics.ID)
public final class AppliedWheelistics {
    public static final String ID = "applied_wheelistics";

    public AppliedWheelistics(IEventBus bus, ModContainer container) {
        NeoForgeCoreBootstrap.registerMod(ID, bus, container);
        ModRegistries.register(bus);
        ModNetwork.register();
        WheelchairConfig.INSTANCE.load();
        NeoForge.EVENT_BUS.register(new PowerCutEjectionTracker());
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(ID, path);
    }
}
