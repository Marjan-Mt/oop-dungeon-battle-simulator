package com.dt180g.project.stats;

import com.dt180g.project.support.AppConfig;

/**
 * A combat stat (like Attack Power or Magic Power).
 * It uses one attribute (like Strength) and one trait (like Attack Rate)
 * to calculate its value.
 * Inherits from BaseStat.
 * @author Marjan Motafeghizenoz
 */
public final class CombatStat extends BaseStat {

    /** The attribute this combat stat relies on (e.g., Strength). */
    private final BaseStat attributeReliance;

    /** The trait this combat stat relies on (e.g., Attack Rate). */
    private final BaseStat traitReliance;

    /**
     * Constructs a CombatStat with the given name, attribute, and trait dependencies.
     * The base value is initialized to zero and computed dynamically.
     * @param statName the name of the combat stat (e.g., "Magic Power")
     * @param attribute the attribute stat this combat stat depends on
     * @param trait the trait stat this combat stat depends on
     */
    public CombatStat(final String statName, final BaseStat attribute, final BaseStat trait) {
        super(statName, 0); // base value starts at 0; will be calculated dynamically
        this.attributeReliance = attribute;
        this.traitReliance = trait;
    }

    /**
     * Calculates the base value of this combat stat.
     * Computed as the sum of the modified values of the attribute and trait,
     * each multiplied by the combat stat multiplier defined in {@link AppConfig}.
     * The result is rounded to the nearest integer.
     * @return the calculated base value of the combat stat
     */
    @Override
    public int getBaseValue() {
        double attrImpact = attributeReliance.getModifiedValue() * AppConfig.COMBAT_STAT_MULTIPLIER;
        double traitImpact = traitReliance.getModifiedValue() * AppConfig.COMBAT_STAT_MULTIPLIER;
        return (int) Math.round(attrImpact + traitImpact);
    }

    /**
     * Returns the final modified value of this combat stat,
     * including the base value plus any additional modifiers.
     * @return the total modified value of the combat stat
     */
    @Override
    public int getModifiedValue() {
        return getBaseValue() + getTotalModifier();
    }
}
