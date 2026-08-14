package net.sniffth.create_black_gold.recipe.distillation;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.processing.recipe.ProcessingRecipe;
import com.simibubi.create.content.processing.recipe.ProcessingRecipeBuilder;
import com.simibubi.create.foundation.recipe.IRecipeTypeInfo;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.sniffth.create_black_gold.recipe.AllRecipes;

public class DistillationRecipe extends ProcessingRecipe<DistillationRecipeWrapper, DistillationRecipeParams> {
    public static final IRecipeTypeInfo TYPE_INFO = new IRecipeTypeInfo() {
        @Override
        public ResourceLocation getId() {
            return ResourceLocation.fromNamespaceAndPath("create_black_gold", "distillation");
        }

        @Override
        public <T extends RecipeSerializer<?>> T getSerializer() {
            return (T) AllRecipes.DISTILLATION.get();
        }

        @Override
        public <V extends RecipeInput, R extends Recipe<V>> RecipeType<R> getType() {
            return (RecipeType<R>) AllRecipes.DISTILLATION_TYPE.get();
        }
    };

    public DistillationRecipe(DistillationRecipeParams params) {
        super(TYPE_INFO, params);
    }

    @Override
    protected int getMaxInputCount() {
        return 0;
    }

    @Override
    protected boolean canRequireHeat() {
        return true;
    }

    @Override
    protected int getMaxFluidInputCount() {
        return 1;
    }

    @Override
    protected int getMaxFluidOutputCount() {
        return 9;
    }

    @Override
    protected int getMaxOutputCount() {
        return 0;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return AllRecipes.DISTILLATION.get();
    }

    @Override
    public boolean matches(DistillationRecipeWrapper distillationRecipeWrapper, Level level) {
        return true;
    }

    @Override
    public RecipeType<?> getType() {
        return AllRecipes.DISTILLATION_TYPE.get();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    public interface Factory<R extends DistillationRecipe> extends ProcessingRecipe.Factory<DistillationRecipeParams, R> {
        R create(DistillationRecipeParams params);
    }

    public static class Builder<R extends DistillationRecipe> extends ProcessingRecipeBuilder<DistillationRecipeParams, R, DistillationRecipe.Builder<R>> {
        public Builder(ProcessingRecipe.Factory<DistillationRecipeParams, R> factory, ResourceLocation recipeId) {
            super(factory, recipeId);
        }

        @Override
        protected DistillationRecipeParams createParams() {
            return new DistillationRecipeParams();
        }

        @Override
        public Builder<R> self() {
            return this;
        }
    }

    public static class Serializer<R extends DistillationRecipe> implements RecipeSerializer<R> {
        private final MapCodec<R> codec;
        private final StreamCodec<RegistryFriendlyByteBuf, R> streamCodec;

        public Serializer(ProcessingRecipe.Factory<DistillationRecipeParams, R> factory) {
            this.codec = ProcessingRecipe.codec(factory, DistillationRecipeParams.CODEC);
            this.streamCodec = ProcessingRecipe.streamCodec(factory, DistillationRecipeParams.STREAM_CODEC);
        }

        @Override
        public MapCodec<R> codec() {
            return codec;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, R> streamCodec() {
            return streamCodec;
        }
    }
}
