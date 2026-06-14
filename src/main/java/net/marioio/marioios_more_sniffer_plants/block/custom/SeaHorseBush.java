package net.marioio.marioios_more_sniffer_plants.block.custom;

import net.marioio.marioios_more_sniffer_plants.particle.ModParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SeagrassBlock;
import net.minecraft.world.level.block.state.BlockState;

public class SeaHorseBush extends SeagrassBlock {
    public SeaHorseBush(Properties p_154496_) {
        super(p_154496_);
    }

    @Override
    public void animateTick(BlockState pState, Level pLevel, BlockPos pPos, RandomSource pRandom) {
        super.animateTick(pState, pLevel, pPos, pRandom);
        if (pRandom.nextDouble() < 0.9) {
            pLevel.addParticle(ModParticles.SEA_HORSE_PARTICLE.get(),
                    pPos.getX() + pRandom.nextDouble()*5-2, pPos.getY() + pRandom.nextDouble()*5-1, pPos.getZ()  + pRandom.nextDouble()*5-2,
                    pRandom.nextDouble() * 0.2 -0.1, pRandom.nextDouble() * 0.2 -0.1, pRandom.nextDouble() * 0.2 -0.1);
        }
    }
}
