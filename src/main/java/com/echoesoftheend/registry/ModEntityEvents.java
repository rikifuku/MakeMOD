package com.echoesoftheend.registry;

import com.echoesoftheend.EndEchoes;
import com.echoesoftheend.entity.AsterKnight;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = EndEchoes.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class ModEntityEvents {
    private ModEntityEvents() {}

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.ASTER_KNIGHT.get(), AsterKnight.createAttributes().build());
    }
}
