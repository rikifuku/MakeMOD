package com.echoesoftheend;

import com.echoesoftheend.registry.ModContent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(EndEchoes.MOD_ID)
public final class EndEchoes {
    public static final String MOD_ID = "endechoes";
    public static final Logger LOGGER = LoggerFactory.getLogger("Echoes of the End");

    public EndEchoes(IEventBus modEventBus) {
        ModContent.register(modEventBus);
        com.echoesoftheend.registry.ModEntities.register(modEventBus);
        com.echoesoftheend.registry.ModBiomeSources.register(modEventBus);
        LOGGER.info("Echoes of the End: content registered.");
    }
}
