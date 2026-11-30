package net.meltedmelt.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

//Debug Mode
@Mixin(ServerPlayerGameMode.class)
public abstract class ServerPlayerGameModeMixin
{
    @Shadow private boolean hasDelayedDestroy;
    @Unique private float fixStartProgress = -1F;

    private static final String GDP = "Lnet/minecraft/world/level/block/state/BlockState;getDestroyProgress(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/BlockGetter;Lnet/minecraft/core/BlockPos;)F";

    @WrapOperation(method = "handleBlockBreakAction", at = @At(value = "INVOKE", target = GDP, ordinal = 0))
    public float test(BlockState instance, Player player, BlockGetter blockGetter, BlockPos blockPos, Operation<Float> original)
    {
        float v = original.call(instance, player, blockGetter, blockPos);
        this.fixStartProgress = v;
        return v;
    }

    @WrapOperation(method = "handleBlockBreakAction", at = @At(value = "INVOKE", target = GDP, ordinal = 0))
    public float test2(BlockState instance, Player player, BlockGetter blockGetter, BlockPos blockPos, Operation<Float> original)
    {
        return fixStartProgress >= 0F ? fixStartProgress : original.call(instance, player, blockGetter, blockPos);
    }

    @WrapOperation(method = "handleBlockBreakAction", at = @At(value = "INVOKE", target = GDP, ordinal = 0))
    public float test3(BlockState instance, Player player, BlockGetter blockGetter, BlockPos blockPos, Operation<Float> original)
    {
        return (hasDelayedDestroy && fixStartProgress >= 0F) ? fixStartProgress : original.call(instance, player, blockGetter, blockPos);
    }
}
