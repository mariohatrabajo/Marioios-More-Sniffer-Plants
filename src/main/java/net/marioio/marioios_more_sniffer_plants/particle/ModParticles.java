package net.marioio.marioios_more_sniffer_plants.particle;

import net.marioio.marioios_more_sniffer_plants.MarioiosMoreSnifferPlants;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModParticles {
    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, MarioiosMoreSnifferPlants.MOD_ID);

    public static final RegistryObject<SimpleParticleType> SEA_HORSE_PARTICLE = PARTICLE_TYPES.register("sea_horse_particle",
            () -> new SimpleParticleType(true));

    public static void register(IEventBus eventBus){
        PARTICLE_TYPES.register(eventBus);
    }
}
