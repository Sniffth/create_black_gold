package net.sniffth.create_black_gold.blocks.distillator;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.equipment.wrench.IWrenchable;
import com.simibubi.create.content.fluids.pipes.IAxisPipe;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.sniffth.create_black_gold.blocks.AllBlockEntityTypes;

public class DistillatorBlock extends HorizontalDirectionalBlock implements IBE<DistillatorBlockEntity>, IAxisPipe, IWrenchable {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;

    public DistillatorBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return null;
    }

    @Override
    public Direction.Axis getAxis(BlockState state) {
        return state.getValue(FACING).getAxis();
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public Class<DistillatorBlockEntity> getBlockEntityClass() {
        return DistillatorBlockEntity.class;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockEntityType<? extends DistillatorBlockEntity> getBlockEntityType() {
        return AllBlockEntityTypes.DISTILLATOR.get();
    }
}
