package net.sniffth.create_black_gold.recipe;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.sniffth.create_black_gold.CreateBlackGold;
import net.sniffth.create_black_gold.recipe.distillation.DistillationRecipe;

import java.util.function.Supplier;

public class AllRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(BuiltInRegistries.RECIPE_SERIALIZER, CreateBlackGold.MOD_ID);
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(BuiltInRegistries.RECIPE_TYPE, CreateBlackGold.MOD_ID);

    private static <T extends Recipe<?>> Supplier<RecipeType<T>> register(String id) {
        return RECIPE_TYPES.register(id, () -> new RecipeType<>() {
            public String toString() {
                return id;
            }
        });
    }

    public static final Supplier<RecipeType<DistillationRecipe>> DISTILLATION_TYPE = register("distillation");
    public static DeferredHolder<RecipeSerializer<?>, RecipeSerializer<DistillationRecipe>> DISTILLATION =
            SERIALIZERS.register("distillation", () -> new DistillationRecipe.Serializer<>(DistillationRecipe::new));

    public static void register(IEventBus event) {
        SERIALIZERS.register(event);
        RECIPE_TYPES.register(event);
    }
}
