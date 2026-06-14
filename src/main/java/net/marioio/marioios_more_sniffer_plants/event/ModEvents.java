package net.marioio.marioios_more_sniffer_plants.event;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MarioiosMoreSnifferPlants.MOD_ID)
public class ModEvents {
    @SubscribeEvent
    public static void onEntityJoin(EntityJoinLevelEvent event) {

        if (!(event.getEntity() instanceof Mob mob)) return;

        if (mob.getMobType() == MobType.ARTHROPOD) {

            if (mob.goalSelector.getAvailableGoals().stream()
                    .anyMatch(g -> g.getGoal() instanceof AttractInsectsGoal)) {
                return;
            }

            mob.goalSelector.addGoal(
                    6,
                    new AttractInsectsGoal(
                            mob,
                            ModBlocks.RAFFLESIA.get(),
                            1.0,
                            16
                    )
            );
        }
    }
}
