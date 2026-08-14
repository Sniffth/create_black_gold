package net.sniffth.create_black_gold.fluids;

import com.tterrag.registrate.util.entry.FluidEntry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DefaultDispenseItemBehavior;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.DispensibleContainerItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.sniffth.create_black_gold.CreateBlackGold;
import org.checkerframework.checker.nullness.qual.NonNull;

import static net.sniffth.create_black_gold.CreateBlackGold.REGISTRATE;

public class AllFluids {
    public static final FluidEntry<BaseFlowingFluid.Flowing> HEAVY_OIL = REGISTRATE.fluid("heavy_oil",
                    CreateBlackGold.rl("block/fluid/heavy_oil"),
                    CreateBlackGold.rl("block/fluid/heavy_oil_flow"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> OIL = REGISTRATE.fluid("oil",
                    CreateBlackGold.rl("block/fluid/oil"),
                    CreateBlackGold.rl("block/fluid/oil"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> LIGHT_OIL = REGISTRATE.fluid("light_oil",
                    CreateBlackGold.rl("block/fluid/light_oil"),
                    CreateBlackGold.rl("block/fluid/light_oil"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> NAPHTHA = REGISTRATE.fluid("naphtha",
                    CreateBlackGold.rl("block/fluid/naphtha"),
                    CreateBlackGold.rl("block/fluid/naphtha"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> LIGHT_FUEL = REGISTRATE.fluid("light_fuel",
                    CreateBlackGold.rl("block/fluid/light_fuel"),
                    CreateBlackGold.rl("block/fluid/light_fuel"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> HEAVY_FUEL = REGISTRATE.fluid("heavy_fuel",
                    CreateBlackGold.rl("block/fluid/heavy_fuel"),
                    CreateBlackGold.rl("block/fluid/heavy_fuel"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> SULPHURIC_NAPHTHA = REGISTRATE.fluid("sulfuric_naphtha",
                    CreateBlackGold.rl("block/fluid/sulfuric_naphtha"),
                    CreateBlackGold.rl("block/fluid/sulfuric_naphtha"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> SULPHURIC_LIGHT_FUEL = REGISTRATE.fluid("sulfuric_light_fuel",
                    CreateBlackGold.rl("block/fluid/sulfuric_light_fuel"),
                    CreateBlackGold.rl("block/fluid/sulfuric_light_fuel"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> SULPHURIC_HEAVY_FUEL = REGISTRATE.fluid("sulfuric_heavy_fuel",
                    CreateBlackGold.rl("block/fluid/sulfuric_heavy_fuel"),
                    CreateBlackGold.rl("block/fluid/sulfuric_heavy_fuel"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block()
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();


    public static final FluidEntry<BaseFlowingFluid.Flowing> SULFURIC_ACID = REGISTRATE.fluid("sulfuric_acid",
                    CreateBlackGold.rl("block/fluid/sulfuric_acid"),
                    CreateBlackGold.rl("block/fluid/sulfuric_acid"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(1)
                    .tickRate(10)
                    .slopeFindDistance(6)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(AcidBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> HYDROCHLORIC_ACID = REGISTRATE.fluid("hydrochloric_acid",
                    CreateBlackGold.rl("block/fluid/hydrochloric_acid"),
                    CreateBlackGold.rl("block/fluid/hydrochloric_acid"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(1)
                    .tickRate(10)
                    .slopeFindDistance(6)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(AcidBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();


    public static final FluidEntry<BaseFlowingFluid.Flowing> NATURAL_GAS = REGISTRATE.fluid("natural_gas",
                    CreateBlackGold.rl("block/fluid/natural_gas"),
                    CreateBlackGold.rl("block/fluid/natural_gas"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(GasBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> SULFURIC_GAS = REGISTRATE.fluid("sulfuric_gas",
                    CreateBlackGold.rl("block/fluid/sulfuric_gas"),
                    CreateBlackGold.rl("block/fluid/sulfuric_gas"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(GasBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> REFINERY_GAS = REGISTRATE.fluid("refinery_gas",
                    CreateBlackGold.rl("block/fluid/refinery_gas"),
                    CreateBlackGold.rl("block/fluid/refinery_gas"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(GasBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> METHANE = REGISTRATE.fluid("methane",
                    CreateBlackGold.rl("block/fluid/methane"),
                    CreateBlackGold.rl("block/fluid/methane"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(GasBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> ETHANE = REGISTRATE.fluid("ethane",
                    CreateBlackGold.rl("block/fluid/ethane"),
                    CreateBlackGold.rl("block/fluid/ethane"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(GasBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> BUTANE = REGISTRATE.fluid("butane",
                    CreateBlackGold.rl("block/fluid/butane"),
                    CreateBlackGold.rl("block/fluid/butane"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(GasBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();

    public static final FluidEntry<BaseFlowingFluid.Flowing> LPG = REGISTRATE.fluid("lpg",
                    CreateBlackGold.rl("block/fluid/lpg"),
                    CreateBlackGold.rl("block/fluid/lpg"))
            .properties(b -> b.viscosity(1500)
                    .density(500))
            .fluidProperties(p -> p.levelDecreasePerBlock(2)
                    .tickRate(25)
                    .slopeFindDistance(3)
                    .explosionResistance(100f))
            .source(BaseFlowingFluid.Source::new)
            .block(GasBlock::new)
            .build()
            .bucket()
            .onRegister(AllFluids::registerFluidDispenseBehavior)
            .build()
            .register();


    private static final DispenseItemBehavior DEFAULT = new DefaultDispenseItemBehavior();
    private static final DispenseItemBehavior DISPENSE_FLUID = new DefaultDispenseItemBehavior(){
        @Override
        protected @NonNull ItemStack execute(BlockSource pSource, ItemStack pStack) {
            DispensibleContainerItem dispensibleContainerItem = (DispensibleContainerItem) pStack.getItem();
            BlockPos pos = pSource.pos().relative(pSource.state().getValue(DispenserBlock.FACING));
            Level level = pSource.level();
            if (dispensibleContainerItem.emptyContents(null, level, pos, null, pStack)) {
                return new ItemStack(Items.BUCKET);
            }
            return DEFAULT.dispense(pSource, pStack);
        }
    };
    private static void registerFluidDispenseBehavior(BucketItem bucket) {
        DispenserBlock.registerBehavior(bucket, DISPENSE_FLUID);
    }
    public static void register(IEventBus eventBus) {}
}
