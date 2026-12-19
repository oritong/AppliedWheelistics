package com.oritong.applied_wheelistics.client;

import com.oritong.applied_wheelistics.AppliedWheelistics;
import com.oritong.applied_wheelistics.menu.WheelchairMenu;
import com.oritong.applied_wheelistics.network.ModNetwork;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

final class WheelchairScreen extends AbstractContainerScreen<WheelchairMenu> {
    private static final ResourceLocation BUTTON = AppliedWheelistics.id("textures/gui/red_button.png");

    WheelchairScreen(WheelchairMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        titleLabelY = 9;
    }

    private Component mode() {
        return Component.translatable("gui.applied_wheelistics.mode." + (menu.chair == null ? 0 : menu.chair.mode()));
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(Button.builder(Component.literal(" "), b -> ModNetwork.send(menu.containerId))
            .bounds(leftPos + 132, topPos + 27, 28, 28)
            .createNarration(text -> Component.translatable("gui.applied_wheelistics.button", mode()))
            .build());
    }

    @Override
    protected void renderBg(GuiGraphics g, float partial, int mouseX, int mouseY) {
        int x = leftPos;
        int y = topPos;
        g.fill(x, y, x + imageWidth, y + imageHeight, 0xff292336);
        g.fill(x + 2, y + 2, x + 174, y + 164, 0xfff1edf6);
        g.fill(x + 3, y + 3, x + 173, y + 163, 0xffc9c7d2);
        g.fill(x + 7, y + 23, x + 169, y + 60, 0xff393348);
        g.fill(x + 7, y + 23, x + 169, y + 25, 0xff976cea);
        for (var slot : menu.slots) {
            int sx = x + slot.x;
            int sy = y + slot.y;
            g.fill(sx - 1, sy - 1, sx + 17, sy + 17, 0xff615d70);
            g.fill(sx, sy, sx + 17, sy + 17, 0xffedeaf4);
            g.fill(sx, sy, sx + 16, sy + 16, 0xff938fa2);
        }
        if (menu.chair != null) {
            g.drawString(font, menu.chair.cardCount() + "/4", x + 102, y + 38, 0xffccfaff);
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partial) {
        renderBackground(g);
        super.render(g, mouseX, mouseY, partial);
        g.blit(BUTTON, leftPos + 138, topPos + 33, 0, 0, 16, 16, 16, 16);
        renderTooltip(g, mouseX, mouseY);
        if (isHovering(132, 27, 28, 28, mouseX, mouseY)) {
            g.renderTooltip(font, Component.translatable("gui.applied_wheelistics.button", mode()), mouseX, mouseY);
        }
    }
}
