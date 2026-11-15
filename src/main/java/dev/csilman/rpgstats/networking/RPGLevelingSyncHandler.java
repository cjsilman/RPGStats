package dev.csilman.rpgstats.networking;

import dev.csilman.rpgstats.dataattachment.RPGLeveling;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.attachment.AttachmentSyncHandler;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class RPGLevelingSyncHandler implements AttachmentSyncHandler<RPGLeveling> {
    @Override
    public void write(@NotNull RegistryFriendlyByteBuf registryFriendlyByteBuf, @NotNull RPGLeveling rpgLeveling, boolean b) {
        RPGLeveling.STREAM_CODEC.encode(registryFriendlyByteBuf, rpgLeveling);
    }

    @Override
    public @Nullable RPGLeveling read(@NotNull IAttachmentHolder iAttachmentHolder, @NotNull RegistryFriendlyByteBuf registryFriendlyByteBuf, @Nullable RPGLeveling rpgLeveling) {
        return RPGLeveling.STREAM_CODEC.decode(registryFriendlyByteBuf);
    }

    @Override
    public boolean sendToPlayer(@NotNull IAttachmentHolder holder, @NotNull ServerPlayer to) {
        // Only send the attachment if they are the attachment holder
        return holder == to;
    }
}
