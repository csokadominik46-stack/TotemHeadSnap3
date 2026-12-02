package com.example.totemheadsnap.mixin;

import com.example.totemheadsnap.TotemHeadSnapClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    // Vanilla entity status 35 is the Totem of Undying activation animation.
    @Inject(method = "handleEntityEvent", at = @At("HEAD"))
    private void totemheadsnap$onEntityEvent(ClientboundEntityEventPacket packet, CallbackInfo ci) {
        if (packet.getEventId() != 35) return;

        Minecraft client = Minecraft.getInstance();
        Entity entity = packet.getEntity(client.level);
        if (entity != null && entity == client.player) {
            TotemHeadSnapClient.onTotemPop(client);
        }
    }
}
