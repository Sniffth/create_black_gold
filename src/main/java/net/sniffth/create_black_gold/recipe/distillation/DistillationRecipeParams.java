package net.sniffth.create_black_gold.recipe.distillation;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeParams;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

import java.util.function.Function;

public class DistillationRecipeParams extends ProcessingRecipeParams {
    public static MapCodec<DistillationRecipeParams> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            codec(DistillationRecipeParams::new).forGetter(Function.identity())
    ).apply(instance, (params) -> {
        return params;
    }));
    public static StreamCodec<RegistryFriendlyByteBuf, DistillationRecipeParams> STREAM_CODEC = streamCodec(DistillationRecipeParams::new);

    @Override
    protected void encode(RegistryFriendlyByteBuf buffer) {
        super.encode(buffer);
    }

    @Override
    protected void decode(RegistryFriendlyByteBuf buffer) {
        super.decode(buffer);
    }
}
