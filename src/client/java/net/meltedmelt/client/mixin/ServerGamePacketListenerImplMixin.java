package net.meltedmelt.client.mixin;

import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

//Debug Mode
@Mixin(ServerGamePacketListenerImpl.class)
public abstract class ServerGamePacketListenerImplMixin
{
    @Shadow
    private ServerPlayer player;

    @Inject(method = "handlePlayerAction", at = @At("HEAD"))
    public void fixLog(ServerboundPlayerActionPacket packet, CallbackInfo ci)
    {
        System.out.println("[BB] t=" + player.level().getGameTime()
        + " " + packet.getAction()
        + " " + packet.getPos()
        + " main=" + player.getMainHandItem());

    }
}
