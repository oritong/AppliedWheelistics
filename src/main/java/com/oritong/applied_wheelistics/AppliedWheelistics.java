package com.oritong.applied_wheelistics;

import com.oritong.applied_wheelistics.config.WheelchairConfig;
import com.oritong.applied_wheelistics.entity.PowerCutEjectionTracker;
import com.oritong.applied_wheelistics.network.ModNetwork;
import com.oritong.applied_wheelistics.registry.ModRegistries;
import com.oritong.chocomocha_core.platform.forge.ForgeCoreBootstrap;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AppliedWheelistics.ID)
public final class AppliedWheelistics {
    public static final String ID = "applied_wheelistics";

    public AppliedWheelistics() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ForgeCoreBootstrap.registerMod(ID, modBus);
        ModRegistries.register(modBus);
        ModNetwork.register();
        WheelchairConfig.INSTANCE.load();
        MinecraftForge.EVENT_BUS.register(PowerCutEjectionTracker.class);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(ID, path);
    }
}
