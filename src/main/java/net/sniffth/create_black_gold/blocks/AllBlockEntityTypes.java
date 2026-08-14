package net.sniffth.create_black_gold.blocks;

import com.tterrag.registrate.util.entry.BlockEntityEntry;
import net.neoforged.bus.api.IEventBus;
import net.sniffth.create_black_gold.blocks.distillator.DistillatorBlockEntity;
import net.sniffth.create_black_gold.blocks.electrolyzer.ElectrolyzerVisual;
import net.sniffth.create_black_gold.blocks.electrolyzer.MechanicalElectrolyzerBlockEntity;
import net.sniffth.create_black_gold.blocks.electrolyzer.MechanicalElectrolyzerRenderer;

import static net.sniffth.create_black_gold.CreateBlackGold.REGISTRATE;

public class AllBlockEntityTypes {
    public static final BlockEntityEntry<DistillatorBlockEntity> DISTILLATOR = REGISTRATE
            .blockEntity("distillator", DistillatorBlockEntity::new)
            .validBlocks(AllBlocks.DISTILLATOR)
            .register();

    public static final BlockEntityEntry<MechanicalElectrolyzerBlockEntity> MECHANICAL_ELECTROLYZER = REGISTRATE
            .blockEntity("mechanical_electrolyzer", MechanicalElectrolyzerBlockEntity::new)
            .visual(() -> ElectrolyzerVisual::new)
            .validBlocks(AllBlocks.MECHANICAL_ELECTROLYZER)
            .renderer(() -> MechanicalElectrolyzerRenderer::new)
            .register();

    public static void register(IEventBus eventBus) {}
}
