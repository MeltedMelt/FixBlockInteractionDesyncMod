package net.meltedmelt.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin
{
    @Shadow
    private boolean isDestroying;

    @Shadow
    @Final
    private Minecraft minecraft;

    /**
     * <p>Fix for  <a href="https://bugs.mojang.com/browse/MC/issues/MC-157404"></></>>
     *
     * <p>Breaking blocks that can be instantly destroyed slowly breaks the targeted block behind them</>
     */
    @ModifyExpressionValue(method = "continueDestroyBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;sameDestroyTarget(Lnet/minecraft/core/BlockPos;)Z"))
    private boolean continueDestroyBlock(boolean original)
    {
        return original && this.isDestroying;
    }

//Debug Mode
//    @Inject(method = "continueDestroyBlock", at = @At("HEAD"))
//    private void test(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir)
//    {
//        var mc = Minecraft.getInstance();
//        System.out.println("[CL] t=" + minecraft.level.getGameTime()
//        + " main=" + minecraft.player.getMainHandItem());
//    }
}

