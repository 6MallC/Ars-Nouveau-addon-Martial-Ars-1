package com.connorm.martial_ars.recipe;

import com.connorm.martial_ars.MartialArs;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MartialRecipes {
    private static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, MartialArs.MODID);
    private static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, MartialArs.MODID);

    public static void register(IEventBus eventBus) {
        RECIPE_TYPES.register(eventBus);
        RECIPE_SERIALIZERS.register(eventBus);
    }
    public static final DeferredHolder<RecipeSerializer<?>, RecipeSerializer<EnchbenchRecipe>> ENCHBENCH_SERIALIZER =
            RECIPE_SERIALIZERS.register("arcaneforge", EnchbenchRecipe.Serializer::new);
    public static final DeferredHolder<RecipeType<?>, RecipeType<EnchbenchRecipe>> ENCHBENCH_TYPE =
            RECIPE_TYPES.register("arcaneforge", registry -> new RecipeType<EnchbenchRecipe>() {
                @Override
                public String toString() {
                    return registry.toString();
                }
            });
}

