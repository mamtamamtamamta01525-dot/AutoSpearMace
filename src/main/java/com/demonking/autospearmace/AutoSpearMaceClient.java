
package com.demonking.autospearmace;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.minecraft.network.chat.Component;

public class AutoSpearMaceClient implements ClientModInitializer {

    public static boolean enabled = true;

    @Override
    public void onInitializeClient() {

        ClientCommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess) -> {

                dispatcher.register(
                    ClientCommandManager.literal("autospearmace")
                        .then(ClientCommandManager.literal("on")
                            .executes(context -> {
                                enabled = true;
                                context.getSource().sendFeedback(
                                    Component.literal("Auto SpearMace enabled!")
                                );
                                return 1;
                            }))
                        .then(ClientCommandManager.literal("off")
                            .executes(context -> {
                                enabled = false;
                                context.getSource().sendFeedback(
                                    Component.literal("Auto SpearMace disabled!")
                                );
                                return 1;
                            }))
                );

                dispatcher.register(
                    ClientCommandManager.literal("spearmace")
                        .then(ClientCommandManager.literal("on")
                            .executes(context -> {
                                enabled = true;
                                return 1;
                            }))
                        .then(ClientCommandManager.literal("off")
                            .executes(context -> {
                                enabled = false;
                                return 1;
                            }))
                );
            }
        );
    }
}
