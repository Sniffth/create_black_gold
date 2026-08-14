package net.sniffth.create_black_gold.recipe.distillation;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.neoforged.neoforge.fluids.FluidStack;
import net.sniffth.create_black_gold.blocks.AllBlocks;

public record DistillationRecipeWrapper(FluidStack input) implements RecipeInput {
    public static DistillationRecipeWrapper fromState(FluidStack input) {
        return new DistillationRecipeWrapper(input);
    }
    @Override
    public ItemStack getItem(int i) {
        return new ItemStack(AllBlocks.DISTILLATOR.asItem());
    }

    @Override
    public int size() {
        return 1;
    }
}
