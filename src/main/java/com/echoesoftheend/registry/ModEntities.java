package com.echoesoftheend.registry;

import com.echoesoftheend.EndEchoes;
import com.echoesoftheend.entity.AsterKnight;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
    private ModEntities() {}

    public static final DeferredRegister.Entities ENTITY_TYPES =
        DeferredRegister.createEntities(EndEchoes.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<AsterKnight>> ASTER_KNIGHT =
        ENTITY_TYPES.registerEntityType(
            "aster_knight",
            AsterKnight::new,
            MobCategory.MONSTER,
            builder -> builder.sized(0.72F, 2.15F).clientTrackingRange(10).updateInterval(3)
        );

    public static void register(IEventBus bus) {
        ENTITY_TYPES.register(bus);
    }
}
