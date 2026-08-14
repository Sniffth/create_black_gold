package net.sniffth.create_black_gold.blocks.electrolyzer;

import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.kinetics.base.RotatingInstance;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;
import com.simibubi.create.foundation.render.AllInstanceTypes;
import dev.engine_room.flywheel.api.instance.Instance;
import dev.engine_room.flywheel.api.visual.DynamicVisual;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.instance.InstanceTypes;
import dev.engine_room.flywheel.lib.instance.OrientedInstance;
import dev.engine_room.flywheel.lib.model.Models;
import dev.engine_room.flywheel.lib.visual.SimpleDynamicVisual;

import java.util.function.Consumer;

public class ElectrolyzerVisual extends SingleAxisRotatingVisual<MechanicalElectrolyzerBlockEntity> implements SimpleDynamicVisual {

    private final RotatingInstance electrolyzerHead;
    private final OrientedInstance electrolyzerPole;
    private final MechanicalElectrolyzerBlockEntity electrolyzer;

    public ElectrolyzerVisual(VisualizationContext context, MechanicalElectrolyzerBlockEntity blockEntity, float partialTick) {
        super(context, blockEntity, partialTick, Models.partial(AllPartialModels.SHAFTLESS_COGWHEEL));

        this.electrolyzer = blockEntity;

        this.electrolyzerHead = instancerProvider().instancer(AllInstanceTypes.ROTATING, Models.partial(net.sniffth.create_black_gold.visual.AllPartialModels.MECHANICAL_ELECTROLYZER_HEAD))
                .createInstance();

        this.electrolyzerPole = instancerProvider().instancer(InstanceTypes.ORIENTED, Models.partial(AllPartialModels.MECHANICAL_MIXER_POLE))
                .createInstance();

        animate(partialTick);
    }

    @Override
    public void beginFrame(DynamicVisual.Context ctx) {
        animate(ctx.partialTick());
    }

    private void animate(float pt) {
        float renderedHeadOffset = electrolyzer.getRenderedHeadOffset(pt);

        transformPole(renderedHeadOffset);
        transformHead(renderedHeadOffset, pt);
    }

    private void transformHead(float renderedHeadOffset, float pt) {
        float speed = electrolyzer.getRenderedHeadRotationSpeed(pt);

        electrolyzerHead.setPosition(getVisualPosition())
                .nudge(0, -renderedHeadOffset, 0)
                .setRotationalSpeed(speed * 2 * RotatingInstance.SPEED_MULTIPLIER)
                .setChanged();
    }

    @Override
    public void updateLight(float partialTick) {
        super.updateLight(partialTick);

        relight(pos.below(), electrolyzerHead);
        relight(electrolyzerPole);
    }


    private void transformPole(float renderedHeadOffset) {
        electrolyzerPole.position(getVisualPosition())
                .translatePosition(0, -renderedHeadOffset, 0)
                .setChanged();
    }

    @Override
    protected void _delete() {
        super._delete();
        electrolyzerPole.delete();
        electrolyzerHead.delete();
    }

    public void collectCrumblingInstances(Consumer<Instance> consumer) {
        super.collectCrumblingInstances(consumer);
        consumer.accept(electrolyzerHead);
        consumer.accept(electrolyzerPole);
    }
}
