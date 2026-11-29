package net.meltedmelt.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MultiPlayerGameMode.class)
public abstract class MultiPlayerGameModeMixin
{
    @Shadow
    private boolean isDestroying;

    /**
     * Can't fix... I'll find the cause later
     * <p>Fix for  <a href="https://bugs.mojang.com/browse/MC/issues/MC-275688"></></>>
     */
//    @Shadow
//    protected abstract void ensureHasSentCarriedItem();
//
//    @Inject(method = "startDestroyBlock", at = @At("HEAD"))
//    private void syncSlot(BlockPos pos, Direction direction, CallbackInfoReturnable<Boolean> cir)
//    {
//        this.ensureHasSentCarriedItem();
//    }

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
}

