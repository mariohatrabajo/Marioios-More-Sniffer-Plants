package net.marioio.marioios_more_sniffer_plants.item;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MarioiosMoreSnifferPlants.MOD_ID);

    // ADD CREATIVE TABS
    public static final RegistryObject<CreativeModeTab> MARIOIOS_MORE_SNIFFER_PLANTS_TAB = CREATIVE_MODE_TABS.register("marioios_more_sniffer_plants_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.RAFFLESIA.get()))
                    .title(Component.translatable("creativetab.marioios_more_sniffer_plants_tab"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        // ADD ITEMS TO THE TAB
                        output.accept(ModItems.LIT_TORCHFLOWER.get());
                        output.accept(ModBlocks.HUNGRY_PITCHER_PLANT.get());
                        output.accept(ModItems.RAFFLESIA_SEEDS.get());
                        output.accept(ModBlocks.RAFFLESIA.get());
                        output.accept(ModItems.GOLDEN_GRASS_SEEDS.get());
                        output.accept(ModBlocks.GOLDEN_GRASS.get());
                        output.accept(ModBlocks.GOLDEN_GRASS_BLOCK.get());
                        output.accept(ModBlocks.SEAHORSE_BUSH.get());

                    }))
                    .build());
    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
