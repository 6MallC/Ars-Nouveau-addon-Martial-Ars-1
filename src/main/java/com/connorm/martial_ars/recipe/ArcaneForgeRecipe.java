package com.connorm.martial_ars.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public record ArcaneForgeRecipe(List<SizedInput> ingredients, ItemStack result) implements Recipe<ArcaneForgeInput> {

    // several sources used as a baseline. thanks to HazenNStuff for this one

    public static final int MAX_INGREDIENTS = 3;

    public record SizedInput(Ingredient ingredient, int count) {

        public static final Codec<SizedInput> CODEC = Codec.withAlternative(
                RecordCodecBuilder.create(instance -> instance.group(
                        Ingredient.CODEC.fieldOf("ingredient").forGetter(SizedInput::ingredient),
                        Codec.INT.optionalFieldOf("count", 1).forGetter(SizedInput::count)
                ).apply(instance, SizedInput::new)),
                Ingredient.CODEC,
                ingredient -> new SizedInput(ingredient, 1)
        );

        public static final StreamCodec<RegistryFriendlyByteBuf, SizedInput> STREAM_CODEC =
                StreamCodec.composite(
                        Ingredient.CONTENTS_STREAM_CODEC, SizedInput::ingredient,
                        ByteBufCodecs.VAR_INT, SizedInput::count,
                        SizedInput::new
                );

        public boolean test(ItemStack stack) {
            return ingredient.test(stack) && stack.getCount() >= count;
        }
    }



    @Override
    public boolean matches(ArcaneForgeInput input, Level level) {
        return findAssignment(input) != null;
    }

    @Nullable
    public int[] findAssignment(ArcaneForgeInput input) {
        if (ingredients.isEmpty() || ingredients.size() > MAX_INGREDIENTS) return null;

        List<Integer> filled = new ArrayList<>(MAX_INGREDIENTS);
        for (int slot = 0; slot < input.mainItems().size(); slot++) {
            if (!input.mainItems().get(slot).isEmpty()) filled.add(slot);
        }

        if (filled.size() != ingredients.size()) return null;

        int[] assignment = new int[ingredients.size()];
        Arrays.fill(assignment, -1);
        boolean[] used = new boolean[filled.size()];

        return solve(input, filled, used, assignment, 0) ? assignment : null;
    }

    private boolean solve(ArcaneForgeInput input, List<Integer> filled, boolean[] used, int[] assignment, int index) {
        if (index >= ingredients.size()) return true;

        SizedInput ingredient = ingredients.get(index);
        for (int i = 0; i < filled.size(); i++) {
            if (used[i]) continue;

            int slot = filled.get(i);
            if (!ingredient.test(input.mainItems().get(slot))) continue;

            used[i] = true;
            assignment[index] = slot;
            if (solve(input, filled, used, assignment, index + 1)) return true;
            used[i] = false;
            assignment[index] = -1;
        }
        return false;
    }

    @Override
    public ItemStack assemble(ArcaneForgeInput arcaneForgeInput, HolderLookup.Provider provider) {
        return  result.copy();
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider provider) {
        return  result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return false;
    }



    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        ingredients.forEach(i -> list.add(i.ingredient()));
        return list;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return MartialRecipes.ARCANEFORGE_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return MartialRecipes.ARCANEFORGE_TYPE.get();
    }
    public static class Serializer implements RecipeSerializer<ArcaneForgeRecipe> {

        public static final MapCodec<ArcaneForgeRecipe> CODEC = RecordCodecBuilder.mapCodec(builder -> builder.group(
                SizedInput.CODEC.listOf().fieldOf("ingredients").flatXmap(list -> {
                    if (list.isEmpty()) {
                        return DataResult.error(() -> "A Star Forge recipe needs at least one ingredient");
                    }
                    if (list.size() > MAX_INGREDIENTS) {
                        return DataResult.error(() -> "A Star Forge recipe accepts at most "
                                + MAX_INGREDIENTS + " ingredients, got " + list.size());
                    }
                    return DataResult.success(list);
                }, DataResult::success).forGetter(ArcaneForgeRecipe::ingredients),

                ItemStack.CODEC.fieldOf("result").forGetter(ArcaneForgeRecipe::result)

        ).apply(builder, ArcaneForgeRecipe::new));

        @Override
        public MapCodec<ArcaneForgeRecipe> codec() {
            return CODEC;
        }

        public static final StreamCodec<RegistryFriendlyByteBuf, ArcaneForgeRecipe> STREAM_CODEC =
                StreamCodec.composite(
                        SizedInput.STREAM_CODEC.apply(ByteBufCodecs.list()), ArcaneForgeRecipe::ingredients,
                        ItemStack.STREAM_CODEC, ArcaneForgeRecipe::result,
                        ArcaneForgeRecipe::new);

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, ArcaneForgeRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}



