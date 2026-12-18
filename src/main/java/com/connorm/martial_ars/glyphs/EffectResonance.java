package com.connorm.martial_ars.glyphs;

import com.hollingsworth.arsnouveau.api.spell.AbstractAugment;
import com.hollingsworth.arsnouveau.api.spell.AbstractEffect;
import com.hollingsworth.arsnouveau.api.spell.IDamageEffect;
import com.hollingsworth.arsnouveau.api.spell.SpellTier;
import com.hollingsworth.arsnouveau.common.spell.augment.*;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Set;

import static com.connorm.martial_ars.MartialArs.prefix;

public class EffectResonance extends AbstractEffect implements IDamageEffect{
    public static EffectResonance INSTANCE = new EffectResonance(prefix("glyph_resonance"), "Resonance Cascade");
    public EffectResonance(ResourceLocation tag, String description) {
        super(tag, description);
    }

    @Override
    protected int getDefaultManaCost() {
        return 350;
    }
    @Override
    public SpellTier defaultTier() {
        return SpellTier.THREE;
    }

    @Override
    protected @NotNull Set<AbstractAugment> getCompatibleAugments() {
        return Set.of();
    }


    @Override
    public String getBookDescription() {
        return "Causes a cylindrical burst of energy to resolve on whatever is hit dealing the remainder of the spell to entities in it's radius." +
                " Then for each entity it resolves on the burst has a chance to make a new instance originating from the hit entity 1 second later" +
                " until it fails or there are no more targets to resolve on.";
    }
    @Override
    public void addAugmentDescriptions(Map<AbstractAugment, String> map) {
        super.addAugmentDescriptions(map);
        map.put(AugmentAmplify.INSTANCE, "Increases Chance by 5% up to a max of 80%");
        map.put(AugmentDampen.INSTANCE, "Decreases Chance by 5%");
        map.put(AugmentAOE.INSTANCE, "Increases the radius of each burst by one");
        map.put(AugmentExtendTime.INSTANCE, "Increases Duration of the Delay by half a second.");
        map.put(AugmentDurationDown.INSTANCE, "Decreases the Duration of the Delay by 1/4 of a second");
        map.put(AugmentSplit.INSTANCE, "Adds an additional initial instance");
        map.put(AugmentSensitive.INSTANCE, "restricts the bursts to only be able to proc once off of any mob");

    }
}
