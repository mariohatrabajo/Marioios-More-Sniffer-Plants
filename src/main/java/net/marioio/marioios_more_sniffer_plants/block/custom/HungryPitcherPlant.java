package net.marioio.marioios_more_sniffer_plants.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TallFlowerBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class HungryPitcherPlant extends TallFlowerBlock {
    public HungryPitcherPlant(Properties p_57296_) {
        super(p_57296_);
    }

    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (!(entity instanceof LivingEntity living)) return;
        if (living.getMobType() != MobType.ARTHROPOD) return;

        // Slow Down
        entity.makeStuckInBlock(state, new Vec3(0.5D, 0.75D, 0.5D));

        if (!level.isClientSide) {
            if (entity.tickCount % 10 == 0 && living.getHealth() > 0) {
                entity.hurt(level.damageSources().generic(), 4.0F);

                level.playSound(
                        null,
                        pos,
                        SoundEvents.SLIME_BLOCK_FALL,
                        SoundSource.BLOCKS,
                        1.0F,
                        1.0F
                );
                ((ServerLevel) level).sendParticles(ParticleTypes.SPORE_BLOSSOM_AIR,
                        pos.getX() + 0.5, pos.getY() + 0.2, pos.getZ() + 0.5,
                        5, 0,0,0,0);
            }
        }
    }
}
