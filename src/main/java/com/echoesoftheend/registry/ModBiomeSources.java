package com.echoesoftheend.registry;

import com.echoesoftheend.EndEchoes;
import com.echoesoftheend.world.biome.AsterEndBiomeSource;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.BiomeSource;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBiomeSources {
    private ModBiomeSources() {}

    public static final DeferredRegister<MapCodec<? extends BiomeSource>> BIOME_SOURCES =
        DeferredRegister.create(Registries.BIOME_SOURCE, EndEchoes.MOD_ID);

    public static void register(IEventBus bus) {
        BIOME_SOURCES.register("aster_end", () -> AsterEndBiomeSource.CODEC);
        BIOME_SOURCES.register(bus);
    }
}
