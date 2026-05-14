package com.dt180g.project.stats;

/**
 * A basic attribute for a character (like Strength or Dexterity).
 * This class uses a name and a base number.
 * It does not change the logic from BaseStat.
 * Used for main stats like Strength and Intelligence.
 * @author Marjan Motafeghizenoz
 */
public final class Attribute extends BaseStat {
    /**
     * Makes a new attribute.
     *
     * @param statName the name of the attribute
     * @param baseValue the starting value
     */
    public Attribute(final String statName, final int baseValue) {
        super(statName, baseValue);
    }
}
