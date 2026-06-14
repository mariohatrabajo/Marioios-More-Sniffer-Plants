package net.marioio.marioios_more_sniffer_plants.block.custom;

import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;
import java.util.Optional;

public class GoldenGrassBlock extends GrassBlock {
    public GoldenGrassBlock(Properties p_53685_) {
        super(p_53685_);
    }

    public void performBonemeal(ServerLevel p_221270_, RandomSource p_221271_, BlockPos p_221272_, BlockState p_221273_) {
        BlockPos $$4 = p_221272_.above();

        label49:
        for(int $$7 = 0; $$7 < 128; ++$$7) {
            BlockPos $$8 = $$4;

            for(int $$9 = 0; $$9 < $$7 / 16; ++$$9) {
                $$8 = $$8.offset(p_221271_.nextInt(3) - 1, (p_221271_.nextInt(3) - 1) * p_221271_.nextInt(3) / 2, p_221271_.nextInt(3) - 1);
                if (!p_221270_.getBlockState($$8.below()).is(this) || p_221270_.getBlockState($$8).isCollisionShapeFullBlock(p_221270_, $$8)) {
                    continue label49;
                }
            }

            BlockState $$10 = p_221270_.getBlockState($$8);

            if ($$10.isAir()) {
                if (p_221271_.nextInt(8) != 0) {
                    if ($$10.isAir()) {
                        if (p_221271_.nextInt(8) == 0) {
                            // flores vanilla
                            List<ConfiguredFeature<?, ?>> flowers =
                                    ((Biome)p_221270_.getBiome($$8).value())
                                            .getGenerationSettings()
                                            .getFlowerFeatures();

                            if (flowers.isEmpty()) {
                                continue;
                            }

                            Holder<PlacedFeature> holder =
                                    ((RandomPatchConfiguration)((ConfiguredFeature<?, ?>)flowers.get(0))
                                            .config()).feature();

                            holder.value().place(
                                    p_221270_,
                                    p_221270_.getChunkSource().getGenerator(),
                                    p_221271_,
                                    $$8
                            );
                        } else {
                            if (ModBlocks.GOLDEN_GRASS.get()
                                    .defaultBlockState()
                                    .canSurvive(p_221270_, $$8)) {

                                p_221270_.setBlock($$8,
                                        ModBlocks.GOLDEN_GRASS.get().defaultBlockState(),
                                        3);
                            }
                        }
                    }
                }

            }
        }

    }
}
