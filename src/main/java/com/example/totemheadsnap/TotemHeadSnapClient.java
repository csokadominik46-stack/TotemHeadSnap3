package com.example.totemheadsnap;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;

public final class TotemHeadSnapClient implements ClientModInitializer {
    private static int popsRequired = 1;
    private static int popCount = 0;

    @Override
    public void onInitializeClient() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, buildContext) ->
            dispatcher.register(ClientCommands.literal("totem")
                .then(ClientCommands.argument("count", IntegerArgumentType.integer(1, 100000))
                    .executes(context -> {
                        popsRequired = IntegerArgumentType.getInteger(context, "count");
                        popCount = 0;
                        // Deliberately silent: no chat/action-bar feedback.
                        return 1;
                    }))
                .executes(context -> 1))
        );
    }

    public static void onTotemPop(net.minecraft.client.Minecraft client) {
        if (client.player == null) return;

        popCount++;
        if (popCount >= popsRequired) {
            // Minecraft pitch -90 means looking straight up.
            client.player.setXRot(-90.0F);
            popCount = 0;
        }
    }
}
