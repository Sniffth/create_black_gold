package net.sniffth.create_black_gold;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.sniffth.create_black_gold.blocks.distillator.DistillatorBlockEntity;

public class CommonEvents {
    @EventBusSubscriber
    public static class ModBusEvents {
        @SubscribeEvent
        public static void registerCapabilities(RegisterCapabilitiesEvent event) {
            DistillatorBlockEntity.registerCapabilities(event);
        }
    }
}
