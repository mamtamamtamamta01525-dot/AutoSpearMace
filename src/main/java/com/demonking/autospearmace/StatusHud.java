
package com.demonking.autospearmace;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.entity.player.Player;

public class StatusHud {

    public static void render(GuiGraphics gui) {
        Minecraft mc = Minecraft.getInstance();

        if (!AutoSpearMaceClient.enabled ||
            mc.player == null ||
            mc.options.hideGui) return;

        int x = gui.guiWidth() - 145;
        int y = 15;

        gui.fill(x - 6, y - 6, x + 135, y + 66, 0xCC101020);

        gui.drawString(mc.font, "AUTO SPEARMACE",
            x, y, 0xFFFFFFFF);

        gui.drawString(mc.font, "DEMONKING",
            x, y + 13, 0xFFB58AFF);

        int hunger = mc.player.getFoodData().getFoodLevel();

        gui.drawString(mc.font, "Hunger: " + hunger + "/20",
            x, y + 28, hunger <= 6 ? 0xFFFF5555 : 0xFF55FF55);

        String target = "No target";

        if (mc.hitResult instanceof EntityHitResult hit &&
            hit.getEntity() instanceof Player player &&
            player != mc.player) {
            target = player.getName().getString();
        }

        gui.drawString(mc.font, "Target: " + target,
            x, y + 43, 0xFFFFFFFF);
    }
}
