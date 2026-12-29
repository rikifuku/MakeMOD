package com.echoesoftheend.client;

import com.echoesoftheend.EndEchoes;
import com.echoesoftheend.registry.ModEntities;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.SlimeRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = EndEchoes.MOD_ID, value = Dist.CLIENT)
public final class ClientModEvents {
    private ClientModEvents() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.ASTER_KNIGHT.get(), ZombieRenderer::new);
        event.registerEntityRenderer(ModEntities.PRISMA_MATRIARCH.get(), SlimeRenderer::new);
    }
}
