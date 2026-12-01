package com.connorm.martial_ars.glyphs;

import com.hollingsworth.arsnouveau.api.spell.*;
import com.hollingsworth.arsnouveau.common.spell.augment.*;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Set;

import static com.connorm.martial_ars.MartialArs.prefix;

public class EffectRefraction extends AbstractEffect implements IDamageEffect, IPotionEffect {

    public static EffectRefraction INSTANCE = new EffectRefraction(prefix("glyph_refraction"), "Refraction");
    // REDO the texture again
    public EffectRefraction(ResourceLocation tag, String description) {
        super(tag, description);
    }
    @Override
    public void buildConfig(ModConfigSpec.Builder builder) {
        super.buildConfig(builder);
        PER_SPELL_LIMIT = builder.comment("The maximum number of times this glyph may appear in a single spell").defineInRange("per_spell_limit", 1, 1, 1);
    }

    @Override
    protected int getDefaultManaCost() {
        return 240  ;
    }

    @Override
    public SpellTier defaultTier() {
        return SpellTier.THREE;
    }

    @Override
    protected @NotNull Set<AbstractAugment> getCompatibleAugments() {
        return Set.of(AugmentAmplify.INSTANCE, AugmentSensitive.INSTANCE, AugmentDampen.INSTANCE,
                AugmentSplit.INSTANCE,AugmentExtendTime.INSTANCE,AugmentDurationDown.INSTANCE);
    }

    @Override
    public int getBaseDuration() {
        return 0;
    }

    @Override
    public int getExtendTimeDuration() {
        return 0;
    }

    @Override
    public String getBookDescription() {
        return "Damage the target with a flurry of slashes over the course of a delay." +
                " Each hit cancels any momentum the target has ." +
                " Refraction will buff subsequent movement glyphs applied after it like launch, pull, gravity and leap." +
                " Using Knockback (or an effect that can be reduced by KB resistance) will apply an effect that nullifies It for a brief time.";
    }
    @Override
    public void addAugmentDescriptions(Map<AbstractAugment, String> map) {
        super.addAugmentDescriptions(map);
        map.put(AugmentAmplify.INSTANCE, "Increases Damage by .5 (25%)");
        map.put(AugmentDampen.INSTANCE, "Decreases Damage by one (50%)");
        map.put(AugmentExtendTime.INSTANCE, "Increases Duration of the Delay by half a second.");
        map.put(AugmentDurationDown.INSTANCE, "Decreases the Duration of the Delay by half.");
        map.put(AugmentSplit.INSTANCE, "Adds an additional Slash");
        map.put(AugmentSensitive.INSTANCE, "Prevents the Hitstun Effect");

    }

}
