package net.marioio.marioios_more_sniffer_plants.event;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.block.Block;

public class AttractInsectsGoal extends Goal {

    private final Mob mob;
    private final double speed;
    private final int radius;
    private final Block targetBlock;

    private BlockPos targetPos;

    public AttractInsectsGoal(Mob mob, Block targetBlock, double speed, int radius) {
        this.mob = mob;
        this.targetBlock = targetBlock;
        this.speed = speed;
        this.radius = radius;
    }

    @Override
    public boolean canUse() {
        // Evitar interferir si ya tiene target (jugador, etc.)
        if (mob.getTarget() != null) return false;

        targetPos = findNearbyBlock();
        return targetPos != null;
    }

    @Override
    public boolean canContinueToUse() {
        return targetPos != null &&
                mob.distanceToSqr(
                        targetPos.getX() + 0.5,
                        targetPos.getY() + 0.5,
                        targetPos.getZ() + 0.5
                ) > 2.0;
    }

    @Override
    public void start() {
        mob.getNavigation().moveTo(
                targetPos.getX(),
                targetPos.getY(),
                targetPos.getZ(),
                speed
        );
    }

    @Override
    public void tick() {
        if (targetPos != null) {
            mob.getNavigation().moveTo(
                    targetPos.getX(),
                    targetPos.getY(),
                    targetPos.getZ(),
                    speed
            );
        }
    }

    private BlockPos findNearbyBlock() {
        BlockPos mobPos = mob.blockPosition();

        for (BlockPos pos : BlockPos.betweenClosed(
                mobPos.offset(-radius, -radius, -radius),
                mobPos.offset(radius, radius, radius))) {

            if (mob.level().getBlockState(pos).getBlock() == targetBlock) {
                return pos;
            }
        }

        return null;
    }
}
