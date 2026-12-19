package com.oritong.applied_wheelistics.network;

import com.oritong.applied_wheelistics.AppliedWheelistics;
import com.oritong.applied_wheelistics.entity.WheelchairEntity;
import com.oritong.applied_wheelistics.menu.WheelchairMenu;
import com.oritong.chocomocha_core.api.network.*;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

public final class ModNetwork {
    private static final NetworkChannel CHANNEL = ChocoNetwork.createChannel(AppliedWheelistics.ID, "main", "1");

    public record Control(int menuId) implements NetworkPacket {
        @Override public ResourceLocation typeId() { return AppliedWheelistics.id("control"); }
        @Override public void encode(FriendlyByteBuf buf) { buf.writeVarInt(menuId); }
    }

    public static void register() {
        CHANNEL.register(Control.class, buf -> new Control(buf.readVarInt()), PacketDirection.PLAY_TO_SERVER,
            (packet, context) -> context.enqueueWork(() -> {
                var player = context.sender();
                if (player == null || !(player.getVehicle() instanceof WheelchairEntity chair)) return;
                if (packet.menuId == -1) chair.jumpOffCable();
                else if (player.containerMenu instanceof WheelchairMenu menu &&
                         menu.containerId == packet.menuId && menu.stillValid(player)) chair.cycleMode();
            }));
    }

    public static void send(int id) {
        CHANNEL.sendToServer(new Control(id));
    }
}
