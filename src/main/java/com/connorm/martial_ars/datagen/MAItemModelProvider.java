package com.connorm.martial_ars.datagen;

import com.connorm.martial_ars.MartialArs;
import com.connorm.martial_ars.registry.MartialRegistry;
import com.google.common.base.Preconditions;
import com.hollingsworth.arsnouveau.api.registry.GlyphRegistry;
import com.hollingsworth.arsnouveau.api.registry.PerkRegistry;
import com.hollingsworth.arsnouveau.api.registry.RitualRegistry;
import com.hollingsworth.arsnouveau.common.items.Glyph;
import com.hollingsworth.arsnouveau.common.items.PerkItem;
import com.hollingsworth.arsnouveau.common.items.RitualTablet;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.function.Supplier;

import static com.hollingsworth.arsnouveau.setup.registry.RegistryHelper.getRegistryName;

public class MAItemModelProvider extends ItemModelProvider {
    public MAItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MartialArs.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // Basic
        basicItem(MartialRegistry.SourceIngot.get());
        basicItem(MartialRegistry.SourceMatrix.get());
        basicItem(MartialRegistry.BlankInlay.get());
        basicItem(MartialRegistry.DelayInlay.get());
        basicItem(MartialRegistry.LuckInlay.get());
        basicItem(MartialRegistry.AttackInlay.get());
        basicItem(MartialRegistry.DiscountInlay.get());
        basicItem(MartialRegistry.EARTHBAGEL.get());
        basicItem(MartialRegistry.AIRBAGEL.get());
        basicItem(MartialRegistry.FIREBAGEL.get());
        basicItem(MartialRegistry.WATERBAGEL.get());
        basicItem(MartialRegistry.MAGESSHADES.get());
        basicItem(MartialRegistry.MISTBREAKER.get());




        // Handheld
        handheldItem(MartialRegistry.ARMAMENT.get());



        for (PerkItem i : PerkRegistry.getPerkItemMap().values()) {
            try {
                if (i.perk.getRegistryName().getNamespace().equals(MartialArs.MODID))
                    getBuilder(i.perk.getRegistryName().getPath()).parent(new ModelFile.UncheckedModelFile("item/generated")).texture("layer0", itemTexture(i));
            } catch (Exception e) {
                System.out.println("No texture for " + i);
            }
        }
        for (Supplier<Glyph> i : GlyphRegistry.getGlyphItemMap().values()) {
            try {
                if (i.get().spellPart.getRegistryName().getNamespace().equals(MartialArs.MODID))
                    getBuilder(i.get().spellPart.getRegistryName().getPath()).parent(new ModelFile.UncheckedModelFile("item/generated")).texture("layer0", spellTexture(i.get()));
            } catch (Exception e) {
                e.printStackTrace();
                System.out.println("No texture for " + i.get());
            }
        }
        for (RitualTablet i : RitualRegistry.getRitualItemMap().values()) {
            try {
                if (i.ritual.getRegistryName().getNamespace().equals(MartialArs.MODID))
                    getBuilder(i.ritual.getRegistryName().getPath()).parent(new ModelFile.UncheckedModelFile("item/generated")).texture("layer0", itemTexture(i));
            } catch (Exception e) {
                System.out.println("No texture for " + i);
            }
        }
    }
    private ResourceLocation registryName(final Item item) {
        return Preconditions.checkNotNull(getRegistryName(item), "Item %s has a null registry name", item);
    }
    private ResourceLocation itemTexture(final Item item) {
        final ResourceLocation name = registryName(item);
        return ResourceLocation.fromNamespaceAndPath(name.getNamespace(), "item" + "/" + name.getPath());
    }
    private ResourceLocation spellTexture(final Item item) {
        final ResourceLocation name = registryName(item);
        return ResourceLocation.fromNamespaceAndPath(name.getNamespace(), "item" + "/" + name.getPath().replace("glyph_", ""));
    }
}
