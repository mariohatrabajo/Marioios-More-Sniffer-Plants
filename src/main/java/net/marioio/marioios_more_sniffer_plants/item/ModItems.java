package net.marioio.marioios_more_sniffer_plants.item;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.marioio.marioios_more_sniffer_plants.item.custom.RafflesiaSeeds;
import net.minecraft.core.Direction;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;


public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MarioiosMoreSnifferPlants.MOD_ID);

    // ADD ITEMS
    public static final RegistryObject<Item> EXAMPLE_SEEDS = ITEMS.register("example_seeds",
            () -> new ItemNameBlockItem(ModBlocks.EXAMPLE_CROP.get(), new Item.Properties()));
    public static final RegistryObject<Item> RAFFLESIA_SEEDS = ITEMS.register("rafflesia_seeds",
            () -> new RafflesiaSeeds(new Item.Properties()));
    public static final RegistryObject<Item> GOLDEN_GRASS_SEEDS = ITEMS.register("golden_grass_seeds",
            () -> new ItemNameBlockItem(ModBlocks.GOLDEN_GRASS_CROP.get(), new Item.Properties()));
    public static final RegistryObject<Item> LIT_TORCHFLOWER = ITEMS.register("lit_torchflower",
        () -> new StandingAndWallBlockItem(
            ModBlocks.LIT_TORCHFLOWER_BLOCK.get(),
            ModBlocks.LIT_TORCHFLOWER_BLOCK_WALL.get(),
            new Item.Properties(),
            Direction.DOWN
        )
    );

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
