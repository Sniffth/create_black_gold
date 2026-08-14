package net.sniffth.create_black_gold.blocks.distillator;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.fluid.SmartFluidTankBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import com.simibubi.create.foundation.utility.BlockHelper;
import dev.engine_room.flywheel.lib.transform.TransformStack;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.data.Couple;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.sniffth.create_black_gold.blocks.AllBlockEntityTypes;
import net.sniffth.create_black_gold.recipe.AllRecipes;
import net.sniffth.create_black_gold.recipe.distillation.DistillationRecipe;
import net.sniffth.create_black_gold.recipe.distillation.DistillationRecipeWrapper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class DistillatorBlockEntity extends SmartBlockEntity implements IHaveGoggleInformation {
    public ScrollValueBehaviour distillationMode;
    public SmartFluidTankBehaviour inputTank;
    public SmartFluidTankBehaviour outputTank;
    public LerpedFloat clientState;
    public float timer = 0;
    public int PROCESSING_TIME = 200;
    private FluidStack fluidStack;
    private @Nullable BlazeBurnerBlock.HeatLevel cachedHeatLevel;
    private Couple<FluidStack> crackCouple;

    public DistillatorBlockEntity(BlockEntityType<?> typeIn, BlockPos pos, BlockState state) {
        super(typeIn, pos, state);
        clientState = LerpedFloat.linear();
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        distillationMode = new ScrollValueBehaviour(Component.translatable("distillation_mode"),
                this, new DistillationModeChoose());
        distillationMode.between(1, 9);
        distillationMode.value = 1;
        distillationMode.withCallback(this::updateValue);
        behaviours.add(distillationMode);

        inputTank = new SmartFluidTankBehaviour(SmartFluidTankBehaviour.INPUT, this, 2, 1000, true);
        behaviours.add(inputTank);

        outputTank = new SmartFluidTankBehaviour(SmartFluidTankBehaviour.OUTPUT, this, 1, 1000, true);
        behaviours.add(outputTank);
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                AllBlockEntityTypes.DISTILLATOR.get(),
                (be, context) -> {
                    if (context == Direction.EAST || context == Direction.UP) {
                        return be.inputTank.getCapability();
                    }
                    if (context == Direction.WEST) {
                        return be.outputTank.forbidInsertion().getCapability();
                    }
                    return null;
                }
        );
    }

    private void updateValue(int value){
        this.level.updateNeighborsAt(this.worldPosition, getBlockState().getBlock());
        clientState.chase(clientState.getValue(), 0.2f, LerpedFloat.Chaser.EXP);
        sendData();
        setChanged();
    }

    private static class DistillationModeChoose extends ValueBoxTransform {
        @Override
        public Vec3 getLocalOffset(LevelAccessor level, BlockPos pos, BlockState state) {
            Direction direction = state.getValue(DistillatorBlock.FACING);
            Vec3 location = VecHelper.voxelSpace(8, 8.0, 15.5);
            location = VecHelper.rotateCentered(location, AngleHelper.horizontalAngle(direction), Direction.Axis.Y);
            return location;
        }

        @Override
        public void rotate(LevelAccessor level, BlockPos pos, BlockState state, PoseStack ms) {
            Direction facing = state.getValue(DistillatorBlock.FACING);
            TransformStack.of(ms)
                    .rotateToFace(facing);
        }

        @Override
        public float getScale() {
            return 0.5f;
        }
    }

    public static BlazeBurnerBlock.HeatLevel getHeatLevelOf(BlockState state) {
        if (state.hasProperty(BlazeBurnerBlock.HEAT_LEVEL))
            return state.getValue(BlazeBurnerBlock.HEAT_LEVEL);
        return AllTags.AllBlockTags.PASSIVE_BOILER_HEATERS.matches(state) && BlockHelper.isNotUnheated(state)
                ? BlazeBurnerBlock.HeatLevel.SMOULDERING
                : BlazeBurnerBlock.HeatLevel.NONE;
    }

    @NotNull BlazeBurnerBlock.HeatLevel getHeatLevel() {
        if (cachedHeatLevel == null) {
            if (level == null)
                return BlazeBurnerBlock.HeatLevel.NONE;

            cachedHeatLevel = getHeatLevelOf(level.getBlockState(getBlockPos().below(1)));
        }
        return cachedHeatLevel;
    }

    @Override
    public void tick() {
        super.tick();
        cachedHeatLevel = null;

        if (level == null || level.isClientSide()) {
            return;
        }

        timer++;
        if (timer >= PROCESSING_TIME) {
            timer = 0;
            ActivateRecipeDistillation();
        }
    }

    public void ActivateRecipeDistillation() {
        fluidStack = inputTank.getPrimaryHandler().getFluid();
        DistillationRecipeWrapper inputCheck = DistillationRecipeWrapper.fromState(fluidStack);
        Optional<RecipeHolder<DistillationRecipe>> recipe = level.getRecipeManager()
                .getRecipeFor(AllRecipes.DISTILLATION_TYPE.get(), inputCheck, level);

        if (recipe.isPresent() && outputTank.getPrimaryHandler().getCapacity() != outputTank.getPrimaryHandler().getFluidAmount()) {
            int input = recipe.get().value().getFluidIngredients().getFirst().amount();
            if (inputTank.getPrimaryHandler().getFluidAmount() >= input) {
                int mode = distillationMode.getValue();
                FluidStack output = recipe.get().value().getFluidResults().get(Math.min(mode, recipe.get().value().getFluidResults().toArray().length - 1) - 1);
                int filledAmount = outputTank.getPrimaryHandler().fill(output, IFluidHandler.FluidAction.SIMULATE);
                if (filledAmount == output.getAmount()) {
                    outputTank.getPrimaryHandler().fill(output, IFluidHandler.FluidAction.EXECUTE);
                    inputTank.getPrimaryHandler().drain(input, IFluidHandler.FluidAction.EXECUTE);
                }
            }
        }
    }
}
