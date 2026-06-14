package net.marioio.marioios_more_sniffer_plants.datagen;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.marioio.marioios_more_sniffer_plants.item.ModItems;
import net.marioio.marioios_more_sniffer_plants.loot.SubstituteItemModifier;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraftforge.common.data.GlobalLootModifierProvider;
import net.minecraftforge.common.loot.LootTableIdCondition;

public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {
    public ModGlobalLootModifiersProvider(PackOutput output) {
        super(output, MarioiosMoreSnifferPlants.MOD_ID);
    }

    @Override
    protected void start() {
        add("rafflesia_seeds_from_sniffer", new SubstituteItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(new ResourceLocation("gameplay/sniffer_digging")).build()
        }, ModItems.RAFFLESIA_SEEDS.get(), 0.1f, 1));
        add("golden_grass_seeds_from_sniffer", new SubstituteItemModifier(new LootItemCondition[] {
                new LootTableIdCondition.Builder(new ResourceLocation("gameplay/sniffer_digging")).build()
        }, ModItems.GOLDEN_GRASS_SEEDS.get(), 0.1f, 3));
    }
}
