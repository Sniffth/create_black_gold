package net.sniffth.create_black_gold.blocks;

import com.simibubi.create.content.processing.AssemblyOperatorBlockItem;
import com.simibubi.create.foundation.data.AssetLookup;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.infrastructure.config.CStress;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.sniffth.create_black_gold.blocks.distillator.DistillatorBlock;
import net.sniffth.create_black_gold.blocks.distillator.DistillatorBlockEntity;
import net.sniffth.create_black_gold.blocks.electrolyzer.MechanicalElectrolyzerBlock;

import static com.simibubi.create.foundation.data.ModelGen.customItemModel;
import static com.simibubi.create.foundation.data.TagGen.axeOrPickaxe;
import static com.simibubi.create.foundation.data.TagGen.pickaxeOnly;
import static net.sniffth.create_black_gold.CreateBlackGold.REGISTRATE;
import static net.sniffth.create_black_gold.CreateBlackGold.rl;

public class AllBlocks {
    public static final BlockEntry<DistillatorBlock> DISTILLATOR = REGISTRATE.block("distillator", DistillatorBlock::new)
            .initialProperties(() -> Blocks.COPPER_BLOCK)
            .properties(p -> p.mapColor(DyeColor.ORANGE))
            .transform(pickaxeOnly())
            .blockstate((ctx, prov) -> prov.horizontalBlock(ctx.get(),
                    prov.models().getExistingFile(rl("block/distillator"))))
            .blockEntity(DistillatorBlockEntity::new)
            .build()
            .item()
            .build()
            .register();

    public static final BlockEntry<MechanicalElectrolyzerBlock> MECHANICAL_ELECTROLYZER = REGISTRATE.block("mechanical_electrolyzer",
            MechanicalElectrolyzerBlock::new)
            .initialProperties(SharedProperties::stone)
            .properties(p -> p.noOcclusion()
                    .mapColor(MapColor.STONE))
            .transform(axeOrPickaxe())
            .blockstate((c, p) -> p.simpleBlock(c.getEntry(), AssetLookup.partialBaseModel(c, p)))
            .addLayer(() -> RenderType::cutoutMipped)
            .item(AssemblyOperatorBlockItem::new)
            .transform(customItemModel())
            .register();

    public static void register(IEventBus eventBus) {}
}
