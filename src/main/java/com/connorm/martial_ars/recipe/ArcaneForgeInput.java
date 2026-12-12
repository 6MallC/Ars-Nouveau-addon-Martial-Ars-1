package com.connorm.martial_ars.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;

import java.util.List;

public record ArcaneForgeInput(List<ItemStack> mainItems) implements RecipeInput {

        @Override
        public ItemStack getItem(int index) {
            return mainItems.get(index);
        }

        @Override
        public int size() {
            return mainItems.size();
        }

        @Override
        public boolean isEmpty() {
            return mainItems.stream().allMatch(ItemStack::isEmpty);
        }
    }
