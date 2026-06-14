package net.marioio.marioios_more_sniffer_plants.datagen;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MarioiosMoreSnifferPlants.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {

        this.tag(BlockTags.CROPS)
                .add(ModBlocks.RAFFLESIA_CROP.get())
                .add(ModBlocks.GOLDEN_GRASS_CROP.get());

        this.tag(BlockTags.FLOWERS)
                .add(ModBlocks.LIT_TORCHFLOWER_BLOCK.get());
        this.tag(BlockTags.SMALL_FLOWERS)
                .add(ModBlocks.LIT_TORCHFLOWER_BLOCK.get());
        this.tag(BlockTags.FLOWER_POTS)
                .add(ModBlocks.POTTED_LIT_TORCHFLOWER.get());
        this.tag(BlockTags.CLIMBABLE)
                .add(ModBlocks.RAFFLESIA_CROP.get());

        this.tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ModBlocks.GOLDEN_GRASS_BLOCK.get());
        this.tag(BlockTags.ANIMALS_SPAWNABLE_ON)
                .add(ModBlocks.GOLDEN_GRASS_BLOCK.get());
        this.tag(BlockTags.BAMBOO_PLANTABLE_ON)
                .add(ModBlocks.GOLDEN_GRASS_BLOCK.get());
        this.tag(BlockTags.DEAD_BUSH_MAY_PLACE_ON)
                .add(ModBlocks.GOLDEN_GRASS_BLOCK.get());
        this.tag(BlockTags.SNIFFER_DIGGABLE_BLOCK)
                .add(ModBlocks.GOLDEN_GRASS_BLOCK.get());
        this.tag(BlockTags.SNIFFER_EGG_HATCH_BOOST)
                .add(ModBlocks.GOLDEN_GRASS_BLOCK.get());
        this.tag(BlockTags.VALID_SPAWN)
                .add(ModBlocks.GOLDEN_GRASS_BLOCK.get());
        this.tag(BlockTags.DIRT)
                .add(ModBlocks.GOLDEN_GRASS_BLOCK.get());


        // Para que se conecten
        this.tag(BlockTags.FENCES);
        this.tag(BlockTags.FENCE_GATES);
        this.tag(BlockTags.WALLS);
    }
}
