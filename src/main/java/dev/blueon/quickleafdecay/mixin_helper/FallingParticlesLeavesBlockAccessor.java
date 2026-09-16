package dev.blueon.quickleafdecay.mixin_helper;

import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;

public interface FallingParticlesLeavesBlockAccessor {
    void quickleafdecay$spawnFallingLeavesParticle(Level world, BlockPos pos, RandomSource random);
}
