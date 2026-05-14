package com.dt180g.project.stats;

/**
 * A trait is a stat for things like health or stamina.
 * This class uses a name and a base number.
 * It does not change how BaseStat works.
 * Used for extra stats like Vitality and Energy.
 * @author Marjan Motafeghizenoz
 */
public final class Trait extends BaseStat {
    /**
     * Makes a new trait.
     * @param statName the name of the trait
     * @param baseValue the starting value
     */
    public Trait(final String statName, final int baseValue) {
        super(statName, baseValue);
    }
}
