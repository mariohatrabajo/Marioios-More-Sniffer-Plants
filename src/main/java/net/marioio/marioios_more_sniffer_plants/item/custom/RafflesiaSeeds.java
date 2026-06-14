package net.marioio.marioios_more_sniffer_plants.item.custom;

import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class RafflesiaSeeds extends Item {
    public RafflesiaSeeds(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        BlockPos pos = pContext.getClickedPos();
        Level level = pContext.getLevel();
        BlockState oldState = level.getBlockState(pos);
        if (oldState.is(Blocks.VINE)){
            // Copy Properties
            BlockState newState = ModBlocks.RAFFLESIA_CROP.get().defaultBlockState()
                    .setValue(VineBlock.NORTH, oldState.getValue(VineBlock.NORTH))
                    .setValue(VineBlock.SOUTH, oldState.getValue(VineBlock.SOUTH))
                    .setValue(VineBlock.EAST, oldState.getValue(VineBlock.EAST))
                    .setValue(VineBlock.WEST, oldState.getValue(VineBlock.WEST))
                    .setValue(VineBlock.UP, oldState.getValue(VineBlock.UP));

            level.setBlock(pos, newState, 3);
            pContext.getItemInHand().setCount(pContext.getItemInHand().getCount()-1);
            level.playSound(pContext.getPlayer(), pos, SoundEvents.CROP_PLANTED, SoundSource.BLOCKS);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.translatable("tooltip.marioios_more_sniffer_plants.rafflesia_seeds"));
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
    }
}
