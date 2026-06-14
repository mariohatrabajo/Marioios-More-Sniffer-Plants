package net.marioio.marioios_more_sniffer_plants.datagen.loot;

import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.marioio.marioios_more_sniffer_plants.block.custom.ExampleCropBlock;
import net.marioio.marioios_more_sniffer_plants.block.custom.RafflesiaCrop;
import net.marioio.marioios_more_sniffer_plants.item.ModItems;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.dropOther(ModBlocks.LIT_TORCHFLOWER_BLOCK.get(), ModItems.LIT_TORCHFLOWER.get());
        this.dropOther(ModBlocks.LIT_TORCHFLOWER_BLOCK_WALL.get(), ModItems.LIT_TORCHFLOWER.get());
        this.add(ModBlocks.POTTED_LIT_TORCHFLOWER.get(), createPotFlowerItemTable(ModBlocks.LIT_TORCHFLOWER_BLOCK.get()));
        this.dropSelf(ModBlocks.RAFFLESIA.get());
        this.add(ModBlocks.HUNGRY_PITCHER_PLANT.get(),
                createDoublePlantWithSeedDrops(ModBlocks.HUNGRY_PITCHER_PLANT.get(),ModBlocks.HUNGRY_PITCHER_PLANT.get()));
        tallFlowerDrop(ModBlocks.HUNGRY_PITCHER_PLANT.get());

        this.add(ModBlocks.GOLDEN_GRASS_BLOCK.get(), silkTouchOtherDrop(ModBlocks.GOLDEN_GRASS_BLOCK.get(), Blocks.DIRT));
        this.add(ModBlocks.GOLDEN_GRASS.get(), createShearsDispatchTable(ModBlocks.GOLDEN_GRASS.get(),
                applyExplosionCondition(ModBlocks.GOLDEN_GRASS.get(),
                        LootItem.lootTableItem(ModBlocks.GOLDEN_GRASS.get()))));
        this.dropSelf(ModBlocks.SEAHORSE_BUSH.get());

        // Crop
        LootItemCondition.Builder lootitemcondition$builder = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(ModBlocks.EXAMPLE_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ExampleCropBlock.AGE, 5)); // Only drop the crop when its age is 5
        this.add(ModBlocks.EXAMPLE_CROP.get(), createCropDrops(ModBlocks.EXAMPLE_CROP.get(), ModItems.EXAMPLE_SEEDS.get(),// Esto seria el item que te da
                ModItems.EXAMPLE_SEEDS.get(), lootitemcondition$builder));

        lootitemcondition$builder = LootItemBlockStatePropertyCondition
                .hasBlockStateProperties(ModBlocks.RAFFLESIA_CROP.get())
                .setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(RafflesiaCrop.AGE, 3)); // Solo suelta si esta crecido del todo
        this.add(ModBlocks.RAFFLESIA_CROP.get(), createCropDrops(ModBlocks.RAFFLESIA_CROP.get(), Item.byBlock(ModBlocks.RAFFLESIA.get()),// Esto seria el item que te da
                ModItems.RAFFLESIA_SEEDS.get(), lootitemcondition$builder));

        this.dropOther(ModBlocks.GOLDEN_GRASS_CROP.get(), ModItems.GOLDEN_GRASS_SEEDS.get());

    }

    private void tallFlowerDrop(Block block) {
        this.add(ModBlocks.HUNGRY_PITCHER_PLANT.get(),
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(ModBlocks.HUNGRY_PITCHER_PLANT.get())
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(DoublePlantBlock.HALF, DoubleBlockHalf.LOWER)))
                                .add(LootItem.lootTableItem(ModBlocks.HUNGRY_PITCHER_PLANT.get()))
                        )
        );
    }

    // Custom function para que suelte entre 2 y 5 items, en este caso
    // click central en createOreDrop para ver todas las funciones vanilla
    protected LootTable.Builder createCopperLikeOreDrops(Block pBlock, Item item) {
        return createSilkTouchDispatchTable(pBlock,
                (LootPoolEntryContainer.Builder)this.applyExplosionDecay(pBlock,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 5.0F)))
                                .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));
    }
    protected LootTable.Builder silkTouchOtherDrop(Block block, Block blockWOSilkTouch) {
        return createSilkTouchDispatchTable(block,
                (LootPoolEntryContainer.Builder)this.applyExplosionDecay(block,
                        LootItem.lootTableItem(blockWOSilkTouch)));
    }


    // Todos los bloques de ModBlocks.BLOCKS que no tengan .noLootTable() tendrán loot table
    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
