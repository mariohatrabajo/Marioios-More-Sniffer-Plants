package net.marioio.marioios_more_sniffer_plants.block.custom;

import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.marioio.marioios_more_sniffer_plants.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class GoldenGrassCrop extends CropBlock {
    public static final int MAX_AGE = 3;
    public static final IntegerProperty AGE = BlockStateProperties.AGE_3;
    public GoldenGrassCrop(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        super.randomTick(pState, pLevel, pPos, pRandom);
        completeGrowth(pLevel, pPos);
    }

    @Override
    public void performBonemeal(ServerLevel pLevel, RandomSource pRandom, BlockPos pPos, BlockState pState) {
        super.performBonemeal(pLevel, pRandom, pPos, pState);
        completeGrowth(pLevel, pPos);
    }

    private void completeGrowth(ServerLevel pLevel, BlockPos pPos){
        BlockState state = pLevel.getBlockState(pPos);
        if (isMaxAge(state)){
            pLevel.setBlock(pPos, ModBlocks.GOLDEN_GRASS.get().defaultBlockState(), 3);
            pLevel.setBlock(pPos.below(), ModBlocks.GOLDEN_GRASS_BLOCK.get().defaultBlockState(), 3);
        }
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.GOLDEN_GRASS_SEEDS.get();
    }

    @Override
    public IntegerProperty getAgeProperty() {
        return this.AGE;
    }

    @Override
    public int getMaxAge() {
        return this.MAX_AGE;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(AGE);
    }
    @Override
    protected int getBonemealAgeIncrease(Level pLevel) {
        return Mth.nextInt(pLevel.random, 1, 2);
    }
}
