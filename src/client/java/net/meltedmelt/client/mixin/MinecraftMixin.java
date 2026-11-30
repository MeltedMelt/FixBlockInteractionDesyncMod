package net.meltedmelt.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin
{
    /**
     * <p>Fix for  <a href="https://bugs.mojang.com/browse/MC/issues/MC-275688"></></>>
     *
     * <p>Breaking a block and swapping hands causes a delayed break</>
     */

    @Shadow public MultiPlayerGameMode gameMode;
    @Shadow public abstract ClientPacketListener getConnection();

    @Unique private final List<Packet<?>> fixdeferred = new ArrayList<>();

    @WrapOperation(method = "handleKeybinds", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;send(Lnet/minecraft/network/protocol/Packet;)V"))
    private void fixdeferSwap(ClientPacketListener instance, Packet packet, Operation<Void> original)
    {
        if (packet instanceof ServerboundPlayerActionPacket packetListener
        && packetListener.getAction() == ServerboundPlayerActionPacket.Action.SWAP_ITEM_WITH_OFFHAND
        && this.gameMode != null && this.gameMode.isDestroying())
        {
            fixdeferred.add(packet);
        }
        else
        {
            original.call(instance, packet);
        }
    }

    @Inject(method = "handleKeybinds", at = @At("TAIL"))
    private void fixflush(CallbackInfo ci)
    {
        if (fixdeferred.isEmpty()) return;
        ClientPacketListener clientPacketListener = getConnection();
        if (clientPacketListener != null) fixdeferred.forEach(clientPacketListener::send);
        fixdeferred.clear();
    }
}
