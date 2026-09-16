package dev.blueon.quickleafdecay.mixin;

import dev.blueon.quickleafdecay.mixin_helper.FallingParticlesLeavesBlockAccessor;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.FallingParticlesLeavesBlock;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

// since 26.3, spawnFallingLeavesParticle lives here instead of LeavesBlock
@Mixin(FallingParticlesLeavesBlock.class)
abstract class FallingParticlesLeavesBlockMixin implements FallingParticlesLeavesBlockAccessor {
	@Shadow
	protected abstract void spawnFallingLeavesParticle(Level world, BlockPos pos, RandomSource random);

	@Override
	public void quickleafdecay$spawnFallingLeavesParticle(Level world, BlockPos pos, RandomSource random) {
		this.spawnFallingLeavesParticle(world, pos, random);
	}
}
