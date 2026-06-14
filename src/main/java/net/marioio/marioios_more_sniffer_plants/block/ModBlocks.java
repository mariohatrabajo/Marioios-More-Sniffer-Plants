package net.marioio.marioios_more_sniffer_plants.block;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.marioio.marioios_more_sniffer_plants.block.custom.*;
import net.marioio.marioios_more_sniffer_plants.item.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MarioiosMoreSnifferPlants.MOD_ID);

    // ADD BLOCKS
    public static final RegistryObject<Block> EXAMPLE_CROP = BLOCKS.register("example_crop",
            () -> new ExampleCropBlock(BlockBehaviour.Properties.copy(Blocks.WHEAT).noOcclusion().noCollission()));
    public static final RegistryObject<Block> LIT_TORCHFLOWER_BLOCK = registerBlock("lit_torchflower_block",
            () -> new Torchflower(BlockBehaviour.Properties.copy(Blocks.TORCH).sound(SoundType.GRASS)));
    public static final RegistryObject<Block> LIT_TORCHFLOWER_BLOCK_WALL = BLOCKS.register("lit_torchflower_block_wall",
            () -> new TorchflowerWall(BlockBehaviour.Properties.copy(Blocks.WALL_TORCH).sound(SoundType.GRASS)));
    public static final RegistryObject<Block> POTTED_LIT_TORCHFLOWER = BLOCKS.register("potted_lit_torchflower",
            () -> new FlowerPotBlock(() -> ((FlowerPotBlock) Blocks.FLOWER_POT), ModBlocks.LIT_TORCHFLOWER_BLOCK,
                    BlockBehaviour.Properties.copy(Blocks.POTTED_TORCHFLOWER).noOcclusion().lightLevel(value -> 15)));
    public static final RegistryObject<Block> RAFFLESIA = registerBlock("rafflesia",
            () -> new Rafflesia(BlockBehaviour.Properties.copy(Blocks.MOSS_CARPET).noOcclusion().noCollission()));
    public static final RegistryObject<Block> RAFFLESIA_CROP = registerBlock("rafflesia_crop",
            () -> new RafflesiaCrop(BlockBehaviour.Properties.copy(Blocks.VINE)));
    public static final RegistryObject<Block> HUNGRY_PITCHER_PLANT = registerBlock("hungry_pitcher_plant",
            () -> new HungryPitcherPlant(BlockBehaviour.Properties.copy(Blocks.PITCHER_PLANT)));
    public static final RegistryObject<Block> GOLDEN_GRASS_CROP = registerBlock("golden_grass_crop",
            () -> new GoldenGrassCrop(BlockBehaviour.Properties.copy(Blocks.WHEAT)));
    public static final RegistryObject<Block> GOLDEN_GRASS_BLOCK = registerBlock("golden_grass_block",
            () -> new GoldenGrassBlock(BlockBehaviour.Properties.copy(Blocks.GRASS_BLOCK)));
    public static final RegistryObject<Block> GOLDEN_GRASS = registerBlock("golden_grass",
            () -> new TallGrassBlock(BlockBehaviour.Properties.copy(Blocks.GRASS)));
    public static final RegistryObject<Block> SEAHORSE_BUSH = registerBlock("seahorse_bush",
            () -> new SeaHorseBush(BlockBehaviour.Properties.copy(Blocks.SEAGRASS)));


    // Registra el bloque
    private static <T extends Block>RegistryObject<T> registerBlock(String name, Supplier<T> block){
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    // Registra el item del bloque
    private static <T extends Block>RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block){
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
