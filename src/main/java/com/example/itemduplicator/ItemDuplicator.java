package com.example.itemduplicator;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ItemDuplicator implements ModInitializer {
    public static final String MOD_ID = "itemduplicator";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.serverboundPlay().register(DuplicatePayload.TYPE, DuplicatePayload.CODEC);

        ServerPlayNetworking.registerGlobalReceiver(DuplicatePayload.TYPE,
                (payload, context) -> duplicateHeldItem(context.player()));

        LOGGER.info("Item Duplicator loaded.");
    }

    private static void duplicateHeldItem(ServerPlayer player) {
        if (player.isSpectator()) {
            return;
        }

        ItemStack held = player.getMainHandItem();
        if (held.isEmpty()) {
            return;
        }

        // copy() clones the count and every data component (enchantments, name, contents...).
        ItemStack duplicate = held.copy();

        // Fills partial stacks and empty slots; any remainder stays in 'duplicate'.
        player.getInventory().add(duplicate);

        // Inventory full (or only partly fit): drop the rest at the player's feet.
        if (!duplicate.isEmpty()) {
            player.drop(duplicate, false);
        }
    }
}
