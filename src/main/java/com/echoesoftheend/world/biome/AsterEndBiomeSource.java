package com.echoesoftheend.world.biome;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.BiomeSource;

import java.util.stream.Stream;

/**
 * Keeps the End's central island in the vanilla End biome and assigns the
 * five Aster biomes to broad regions of the outer islands.
 */
public final class AsterEndBiomeSource extends BiomeSource {
    public static final MapCodec<AsterEndBiomeSource> CODEC = RecordCodecBuilder.mapCodec(instance ->
        instance.group(
            Biome.CODEC.fieldOf("end").forGetter(source -> source.end),
            Biome.CODEC.fieldOf("crystal_forest").forGetter(source -> source.crystalForest),
            Biome.CODEC.fieldOf("abyssal_end").forGetter(source -> source.abyssalEnd),
            Biome.CODEC.fieldOf("floating_ruins").forGetter(source -> source.floatingRuins),
            Biome.CODEC.fieldOf("corrupted_end").forGetter(source -> source.corruptedEnd),
            Biome.CODEC.fieldOf("frozen_end").forGetter(source -> source.frozenEnd)
        ).apply(instance, AsterEndBiomeSource::new)
    );

    private final Holder<Biome> end;
    private final Holder<Biome> crystalForest;
    private final Holder<Biome> abyssalEnd;
    private final Holder<Biome> floatingRuins;
    private final Holder<Biome> corruptedEnd;
    private final Holder<Biome> frozenEnd;

    public AsterEndBiomeSource(
        Holder<Biome> end,
        Holder<Biome> crystalForest,
        Holder<Biome> abyssalEnd,
        Holder<Biome> floatingRuins,
        Holder<Biome> corruptedEnd,
        Holder<Biome> frozenEnd
    ) {
        this.end = end;
        this.crystalForest = crystalForest;
        this.abyssalEnd = abyssalEnd;
        this.floatingRuins = floatingRuins;
        this.corruptedEnd = corruptedEnd;
        this.frozenEnd = frozenEnd;
    }

    @Override
    protected MapCodec<? extends BiomeSource> codec() {
        return CODEC;
    }

    @Override
    protected Stream<Holder<Biome>> collectPossibleBiomes() {
        return Stream.of(end, crystalForest, abyssalEnd, floatingRuins, corruptedEnd, frozenEnd);
    }

    @Override
    public BiomeResolver createResolver(net.minecraft.world.level.biome.Climate.Sampler sampler) {
        return (quartX, quartY, quartZ) -> getBiome(quartX, quartZ);
    }

    private Holder<Biome> getBiome(int quartX, int quartZ) {
        long x = quartX;
        long z = quartZ;

        // The central arena and dragon-fight area retain the original End biome.
        if (x * x + z * z <= 4096L) {
            return end;
        }

        double angle = Math.atan2(z, x) + Math.PI;
        int region = Math.floorMod((int) Math.floor(angle / (Math.PI * 2.0 / 5.0)), 5);
        return switch (region) {
            case 0 -> crystalForest;
            case 1 -> abyssalEnd;
            case 2 -> floatingRuins;
            case 3 -> corruptedEnd;
            default -> frozenEnd;
        };
    }
}
