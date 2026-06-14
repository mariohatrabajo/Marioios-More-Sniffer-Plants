package net.marioio.marioios_more_sniffer_plants;

import com.mojang.logging.LogUtils;
import net.marioio.marioios_more_sniffer_plants.block.ModBlocks;
import net.marioio.marioios_more_sniffer_plants.fluid.ModFluidTypes;
import net.marioio.marioios_more_sniffer_plants.fluid.ModFluids;
import net.marioio.marioios_more_sniffer_plants.item.ModCreativeModeTabs;
import net.marioio.marioios_more_sniffer_plants.item.ModItems;
import net.marioio.marioios_more_sniffer_plants.loot.ModLootModifiers;
import net.marioio.marioios_more_sniffer_plants.particle.ModParticles;
import net.marioio.marioios_more_sniffer_plants.particle.SeaHorseParticle;
import net.marioio.marioios_more_sniffer_plants.sound.ModSounds;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterParticleProvidersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(MarioiosMoreSnifferPlants.MOD_ID)
public class MarioiosMoreSnifferPlants
{
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "marioios_more_sniffer_plants";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public MarioiosMoreSnifferPlants()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModFluids.register(modEventBus);
        ModFluidTypes.register(modEventBus);
        ModParticles.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModSounds.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        event.enqueueWork(() -> {
            ((FlowerPotBlock) Blocks.FLOWER_POT).addPlant(ModBlocks.LIT_TORCHFLOWER_BLOCK.getId(), ModBlocks.POTTED_LIT_TORCHFLOWER);
        });
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event)
    {
        // Add items to a vanilla creative tab
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS){
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event)
        {
        }

        @SubscribeEvent
        public static void registerParticleProvider(RegisterParticleProvidersEvent event) {
            event.registerSpriteSet(
                    ModParticles.SEA_HORSE_PARTICLE.get(), SeaHorseParticle.Provider::new
            );
        }
    }
}
