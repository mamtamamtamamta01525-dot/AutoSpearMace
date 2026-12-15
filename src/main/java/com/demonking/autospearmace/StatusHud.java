
package com.demonking.autospearmace;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;

public class StatusHud {

    public static String lockedTarget = null;

    public static void lockTarget(Player player) {
        if (player != null) {
            lockedTarget = player.getName().getString();
        }
    }

    public static void clearTarget() {
        lockedTarget = null;
    }

    public static void render(GuiGraphics gui) {

        Minecraft mc = Minecraft.getInstance();

        if (!AutoSpearMaceClient.enabled ||
            mc.player == null ||
            mc.options.hideGui) return;

        int x = gui.guiWidth() - 155;
        int y = 15;

        gui.fill(x - 7, y - 7, x + 148, y + 130, 0xDD101020);
        gui.fill(x - 7, y - 7, x + 148, y - 4, 0xFF9B5CFF);

        gui.drawString(mc.font, "AUTO SPEARMACE", x, y, 0xFFFFFFFF);
        gui.drawString(mc.font, "DEMONKING", x, y + 13, 0xFFB58AFF);

        Entity target = null;

        if (mc.hitResult instanceof EntityHitResult hit
                && hit.getEntity() instanceof Player player
                && player != mc.player) {
            target = player;
        }

        gui.drawString(mc.font, "AIM:", x, y + 30, 0xFFFFFFFF);

        gui.drawString(mc.font,
                target == null ? "NO TARGET" : target.getName().getString(),
                x + 35, y + 30,
                target == null ? 0xFFFF7777 : 0xFF55FF55);

        gui.drawString(mc.font, "LOCKED:", x, y + 44, 0xFFFFFFFF);

        gui.drawString(mc.font,
                lockedTarget == null ? "NONE" : lockedTarget,
                x + 48, y + 44, 0xFF55FF55);

        if (target != null) {
            double distance = mc.player.distanceTo(target);
            gui.drawString(mc.font,
                    String.format("Distance: %.1fm", distance),
                    x, y + 59, 0xFFFFD166);
        }

        int hunger = mc.player.getFoodData().getFoodLevel();

        gui.drawString(mc.font, "Hunger: " + hunger + "/20",
                x, y + 74,
                hunger <= 6 ? 0xFFFF5555 : 0xFF55FF55);

        if (hunger <= 6) {
            gui.drawString(mc.font, "LOW HUNGER!",
                    x, y + 87, 0xFFFF5555);
        }

        gui.drawString(mc.font, "Equipment:", x, y + 101, 0xFFFFFFFF);
        gui.drawString(mc.font, "Spear / Mace / Wind / Pearl",
                x, y + 114, 0xFFB58AFF);
    }
}
