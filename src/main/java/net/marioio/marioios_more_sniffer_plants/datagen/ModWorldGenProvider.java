package net.marioio.marioios_more_sniffer_plants.datagen;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.marioio.marioios_more_sniffer_plants.worldgen.ModBiomeModifier;
import net.marioio.marioios_more_sniffer_plants.worldgen.ModConfiguredFeatures;
import net.marioio.marioios_more_sniffer_plants.worldgen.ModPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModWorldGenProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
            .add(ForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomeModifier::bootstrap);

    public ModWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(MarioiosMoreSnifferPlants.MOD_ID));
    }
}
