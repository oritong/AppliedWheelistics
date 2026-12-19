package com.oritong.applied_wheelistics.menu;

import com.oritong.applied_wheelistics.entity.WheelchairEntity;
import com.oritong.applied_wheelistics.item.WheelchairItem;
import com.oritong.applied_wheelistics.registry.ModRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.*;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;

public final class WheelchairMenu extends AbstractContainerMenu {
    public final WheelchairEntity chair;

    public WheelchairMenu(int id, Inventory inv, RegistryFriendlyByteBuf buf) {
        this(id, inv, (WheelchairEntity) inv.player.level().getEntity(buf.readVarInt()));
    }

    public WheelchairMenu(int id, Inventory inv, WheelchairEntity chair) {
        super(ModRegistries.MENU.get(), id);
        this.chair = chair;
        var slots = chair == null ? new net.minecraft.world.SimpleContainer(4) : chair.cards;
        for (int i = 0; i < 4; i++) {
            addSlot(new Slot(slots, i, 17 + i * 20, 34) {
                @Override public int getMaxStackSize() { return 1; }
                @Override public boolean mayPlace(ItemStack stack) { return WheelchairItem.isCard(stack); }
            });
        }
        for (int i = 0; i < 27; i++)
            addSlot(new Slot(inv, i + 9, 8 + i % 9 * 18, 84 + i / 9 * 18));
        for (int i = 0; i < 9; i++) addSlot(new Slot(inv, i, 8 + i * 18, 142));
    }

    @Override public boolean stillValid(Player player) {
        return chair != null && chair.isAlive() && player.getVehicle() == chair;
    }

    @Override public ItemStack quickMoveStack(Player player, int index) {
        if (!stillValid(player) || index < 0 || index >= slots.size()) return ItemStack.EMPTY;
        Slot slot = slots.get(index);
        ItemStack stack = slot.getItem();
        if (stack.isEmpty()) return ItemStack.EMPTY;
        ItemStack copy = stack.copy();
        if (!(index < 4 ? moveItemStackTo(stack, 4, 40, true) : moveItemStackTo(stack, 0, 4, false)))
            return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, stack);
        return copy;
    }
}
