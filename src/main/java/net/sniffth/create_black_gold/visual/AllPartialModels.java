package net.sniffth.create_black_gold.visual;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.sniffth.create_black_gold.CreateBlackGold;

public class AllPartialModels {
    public static final PartialModel MECHANICAL_ELECTROLYZER_HEAD = block("mechanical_electrolyzer/head");

    private static PartialModel block(String path) {
        return PartialModel.of(CreateBlackGold.rl("block/" + path));
    }
}
