package com.example.itemduplicator;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

public class ItemDuplicatorClient implements ClientModInitializer {
    private static KeyMapping duplicateKey;

    @Override
    public void onInitializeClient() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(ItemDuplicator.MOD_ID, "main"));

        duplicateKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.itemduplicator.duplicate",
                InputConstants.Type.KEYSYM,
                InputConstants.KEY_Z,
                category
        ));

        // Key clicks are only queued while no menu/chat is open, so no screen check is needed.
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (duplicateKey.consumeClick()) {
                if (client.player == null) {
                    continue;
                }
                if (!client.player.getMainHandItem().isEmpty()
                        && ClientPlayNetworking.canSend(DuplicatePayload.TYPE)) {
                    ClientPlayNetworking.send(new DuplicatePayload());
                }
            }
        });
    }
}
