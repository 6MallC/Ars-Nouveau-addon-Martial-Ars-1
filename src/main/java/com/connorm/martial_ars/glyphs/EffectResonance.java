package com.connorm.martial_ars.glyphs;

import com.hollingsworth.arsnouveau.api.spell.AbstractAugment;
import com.hollingsworth.arsnouveau.api.spell.AbstractEffect;
import com.hollingsworth.arsnouveau.api.spell.IDamageEffect;
import com.hollingsworth.arsnouveau.api.spell.SpellTier;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.Set;

import static com.connorm.martial_ars.MartialArs.prefix;

public class EffectResonance extends AbstractEffect implements IDamageEffect{
    public static EffectResonance INSTANCE = new EffectResonance(prefix("glyph_resonance"), "Resonance Cascade");
    public EffectResonance(ResourceLocation tag, String description) {
        super(tag, description);
    }

    @Override
    protected int getDefaultManaCost() {
        return 0;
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
                "Then for each entity it resolves on the burst has a chance to make a new instance originating from the hit entity 1 second later" +
                " until it fails or there are no more targets to resolve on.";
    }
}
