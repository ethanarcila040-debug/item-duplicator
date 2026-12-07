package com.example.itemduplicator;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

/** Empty client-to-server packet meaning "duplicate my held item". */
public record DuplicatePayload() implements CustomPacketPayload {
    public static final Identifier ID =
            Identifier.fromNamespaceAndPath(ItemDuplicator.MOD_ID, "duplicate");

    public static final CustomPacketPayload.Type<DuplicatePayload> TYPE =
            new CustomPacketPayload.Type<>(ID);

    public static final StreamCodec<RegistryFriendlyByteBuf, DuplicatePayload> CODEC =
            StreamCodec.unit(new DuplicatePayload());

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
