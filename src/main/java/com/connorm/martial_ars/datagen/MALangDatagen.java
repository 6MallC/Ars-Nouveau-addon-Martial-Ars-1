package com.connorm.martial_ars.datagen;

import com.connorm.martial_ars.MartialArs;
import com.hollingsworth.arsnouveau.api.registry.GlyphRegistry;
import com.hollingsworth.arsnouveau.api.registry.PerkRegistry;
import com.hollingsworth.arsnouveau.api.registry.RitualRegistry;
import com.hollingsworth.arsnouveau.api.spell.AbstractAugment;
import com.hollingsworth.arsnouveau.api.spell.AbstractSpellPart;
import com.hollingsworth.arsnouveau.common.items.Glyph;
import com.hollingsworth.arsnouveau.common.items.PerkItem;
import com.hollingsworth.arsnouveau.common.items.RitualTablet;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.LanguageProvider;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class MALangDatagen extends LanguageProvider {

    public MALangDatagen(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        add("item.martial_ars.source_ingot", "Magenesium Ingot");
        add("item.martial_ars.source_matrix", "Source Matrix");
        add("block.martial_ars.sourceingot_block", "Block of Magenesium");
        add("item.martial_ars.mushroom_wand", "Mushroom Wand");
        add("creativetab.martial_ars.main", "Martial Ars");
        add("tooltip.martial_ars.mushroom_wand.tooltip", "Turns grass into Mycelium.");
        add("tooltip.martial_ars.mushroom_wand.shift", "Made for a really fungi (Coytn) who has also released the mod Mycomancy and yes, you ARE being compelled to check it out. Unfortunately there isn't mushroom for the list of errors you have helped me fix. So I will have to spore you the details.");
        add("tooltip.martial_ars.source_ingot.tooltip", "Made from using source to force Iron to resonate with the trace amounts of Magenisium already present in the ingot.");
        add("item.martial_ars.enchanters_spear", "Enchanter's Spear");
        add("item.martial_ars.spear_handle", "Enchanter's Spear Handle");
        add("item.martial_ars.spear_head","Enchanter's Spear Head");
        add("item.martial_ars.enchanters_kunai","Enchanter's Kunai");
        add("item.martial_ars.blank_inlay","Blank Etching");
        add("item.martial_ars.delay_inlay", "Delay Etching");
        add("item.martial_ars.luck_inlay", "Luck Etching");
        add("item.martial_ars.attack_inlay", "Attack Etching");
        add("item.martial_ars.discount_inlay", "Discount Etching");
        add("item.martial_ars.kunai_handle", "Enchanter's Kunai Handle");
        add("item.martial_ars.kunai_blade", "Enchanter's Kunai Blade");
        add("martial_ars.spear.invalid", "Hey uh, take the form glyph off your spell and try again.");
        add("item.martial_ars.sword.geomancy", "Earth Sword");
        add("item.martial_ars.sword.aquamancy", "Water Sword");
        add("item.martial_ars.sword.aeromancy", "Air Sword");
        add("item.martial_ars.sword.pyromancy", "Fire Sword");
        add("item.martial_ars.aero.blade", "Air Blade");
        add("item.martial_ars.aero.hilt", "Air Hilt");
        add("item.martial_ars.aqua.blade", "Water Blade");
        add("item.martial_ars.aqua.hilt", "Water Hilt");
        add("item.martial_ars.geo.blade", "Earth Blade");
        add("item.martial_ars.geo.hilt", "Earth Hilt");
        add("item.martial_ars.pyro.blade", "Fire Blade");
        add("item.martial_ars.pyro.hilt", "File Hilt");
        add("item.martial_ars.earth_bagel", "Bane of Earth");
        add("item.martial_ars.air_bagel", "Bane of Air");
        add("item.martial_ars.fire_bagel", "Bane of Fire");
        add("item.martial_ars.water_bagel", "Bane of Water");
        add("effect.martial_ars.repairing", "Repairing");
        add("attributes.martial_ars.earth_potency","Earth Potency");
        add("attributes.martial_ars.air_potency","Air Potency");
        add("attributes.martial_ars.water_potency","Water Potency");
        add("attributes.martial_ars.fire_potency","Fire Potency");
        add("item.martial_ars.mages_shades_item", "Mage's Shades");
        add("tooltip.martial_ars.mages_shades.base", "Shades for one of great endurance. These give Mage Sight when worn.");
        add("tooltip.martial_ars.mages_shades.shift", "Made for Odinshi.");
        add("item.martial_ars.archmage.armament", "Archmage Armament");
        add("effect.martial_ars.mana_decay", "Mana Decay");
        add("item.martial_ars.mistbreaker", "Mistbreaker");
        add("tooltip.martial_ars.mistbreaker.base", "Commonly worn by the Mistkin. This ring conceals and empowers you while you are within the embrace of a mist cloud. Offering Speed and Strength.");
        add("item.martial_ars.abjurant_mace", "Abjurant Mace");
        add("block.martial_ars.arcane_forge", "Enchanter's Workbench");
        add("arcaneforge","Enchanter's Workbench");
        add("item.martial_ars.abjurant_head", "Abjurant Head");
        add("item.martial_ars.abjurant_handle", "Abjurant Handle");
        add("martial_ars.thread_of", "Thread of %s");
        add("item.martial_ars.origin_thread_blank", "Blank Origin Thread");
        add("attributes.martial_ars.ailment_duration","Ailment Duration");
        add("attributes.martial_ars.whirli_heal","Healing Multiplier");
        add("effect.martial_ars.contaminate_effect", "Contaminate");
        add("effect.martial_ars.evaporate_effect", "Evaporate");
        add("effect.martial_ars.electrocute_effect", "Electrocute");


        // add("", "");

            for (RitualTablet i : RitualRegistry.getRitualItemMap().values()) {
                if (i.ritual.getRegistryName().getNamespace().equals(MartialArs.MODID)) {
                    add("martial_ars.ritual_desc." + i.ritual.getRegistryName().getPath(), i.ritual.getLangDescription());
                    add("item.martial_ars." + i.ritual.getRegistryName().getPath(), i.ritual.getLangName());
                }
            }
        for (PerkItem i : PerkRegistry.getPerkItemMap().values()) {
            if (i.perk.getRegistryName().getNamespace().equals(MartialArs.MODID) && !i.perk.getRegistryName().getPath().equals("blank_thread")) {
                add("martial_ars.perk_desc." + i.perk.getRegistryName().getPath(), i.perk.getLangDescription());
                add("item.martial_ars." + i.perk.getRegistryName().getPath(), i.perk.getLangName());
            }
        }
        for (Supplier<Glyph> supplier : GlyphRegistry.getGlyphItemMap().values()) {
            Glyph glyph = supplier.get();
            AbstractSpellPart spellPart = glyph.spellPart;
            ResourceLocation registryName = glyph.spellPart.getRegistryName();
            if (registryName.getNamespace().equals(MartialArs.MODID)) {
                add("martial_ars.glyph_desc." + registryName.getPath(), spellPart.getBookDescription());
                add("martial_ars.glyph_name." + registryName.getPath(), spellPart.getName());

                Map<AbstractAugment, String> augmentDescriptions = new HashMap<>();
                spellPart.addAugmentDescriptions(augmentDescriptions);

                for (AbstractAugment augment : augmentDescriptions.keySet()) {
                    add("ars_nouveau.augment_desc." + registryName.getPath() + "_" + augment.getRegistryName().getPath(), augmentDescriptions.get(augment));
                }
            }
        }
    }
}



