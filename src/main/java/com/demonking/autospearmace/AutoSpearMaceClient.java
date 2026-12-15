package com.demonking.autospearmace;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;

public class AutoSpearMaceClient implements ClientModInitializer {

    public static boolean enabled = true;

    @Override
    public void onInitializeClient() {

        HudElementRegistry.attachElementBefore(
            VanillaHudElements.CHAT,
            Identifier.fromNamespaceAndPath("auto_spearmace", "hud"),
            (graphics, tickCounter) -> StatusHud.render(graphics)
        );

        AttackEntityCallback.EVENT.register(
            (player, world, hand, entity, hitResult) -> {
                if (!world.isClientSide() || !enabled) {
                    return InteractionResult.PASS;
                }

                if (entity instanceof Player target
                    && player.getMainHandItem().getItem() instanceof net.minecraft.world.item.SwordItem) {
                    StatusHud.lockTarget(target);
                }

                return InteractionResult.PASS;
            }
        );

        ClientCommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess) -> {

                dispatcher.register(
                    ClientCommandManager.literal("autospearmace")
                        .then(ClientCommandManager.literal("on")
                            .executes(context -> {
                                enabled = true;
                                context.getSource().sendFeedback(
                                    Component.literal("Auto SpearMace ON")
                                );
                                return 1;
                            }))
                        .then(ClientCommandManager.literal("off")
                            .executes(context -> {
                                enabled = false;
                                StatusHud.clearTarget();
                                context.getSource().sendFeedback(
                                    Component.literal("Auto SpearMace OFF")
                                );
                                return 1;
                            }))
                        .then(ClientCommandManager.literal("clear")
                            .executes(context -> {
                                StatusHud.clearTarget();
                                context.getSource().sendFeedback(
                                    Component.literal("Target cleared")
                                );
                                return 1;
                            }))
                );
            }
        );
    }
}

