package com.dt180g.project.stats;

import com.dt180g.project.support.AppConfig;

/**
 * Abstract class for all types of stats (attributes, traits, combat stats).
 * Holds values and modifiers for a stat.
 *
 * @author Marjan Motafeghizenoz
 */
public abstract class BaseStat {
    private final String statName;   // name of the stat (e.g., Strength, Vitality)
    private final int baseValue;     // base value without modifiers
    private int staticModifier;      // permanent modifier (e.g., from gear)
    private int dynamicModifier;     // temporary modifier (e.g., from battle)

    /**
     * Creates a stat with a name and base value.
     *
     * @param statName the name of the stat
     * @param baseValue the starting base value
     */
    protected BaseStat(final String statName, final int baseValue) {
        this.statName = statName;
        this.baseValue = baseValue;
        this.staticModifier = 0;
        this.dynamicModifier = 0;
    }

    /**
     * Gets the name of the stat.
     *
     * @return the stat name
     */
    public String getStatName() {
        return statName;
    }

    /**
     * Gets the base value of the stat (without any modifiers).
     *
     * @return the base value
     */
    public int getBaseValue() {
        return baseValue;
    }

    /**
     * Gets the static modifier value (permanent bonus).
     *
     * @return the static modifier
     */
    public int getStaticModifier() {
        return staticModifier;
    }

    /**
     * Gets the total of static and dynamic modifiers.
     *
     * @return the total modifier value
     */
    public int getTotalModifier() {
        return staticModifier + dynamicModifier;
    }

    /**
     * Gets the final stat value including modifiers.
     *
     * @return the modified stat value
     */
    public int getModifiedValue() {
        return baseValue + getTotalModifier();
    }

    /**
     * Adjusts the static modifier (e.g., from gear bonuses).
     *
     * @param modifier the value to add to the static modifier
     */
    public void adjustStaticModifier(final int modifier) {
        staticModifier += modifier;
    }

    /**
     * Adjusts the dynamic modifier (e.g., from temporary effects like combat).
     *
     * @param modifier the value to add to the dynamic modifier
     */
    public void adjustDynamicModifier(final int modifier) {
        dynamicModifier += modifier;
    }

    /**
     * Resets the dynamic modifier to 0 (e.g., at the end of a round).
     */
    public void resetDynamicModifier() {
        dynamicModifier = 0;
    }

    /**
     * Converts the stat to a readable string format with color codes.
     *
     * @return a string representation of the stat with color formatting
     */
    @Override
    public String toString() {
        String paddedName = String.format("%-17s", statName);
        String paddedBase = String.format("%3d", baseValue);
        String paddedMod = String.format("%+3d", getTotalModifier());

        return String.format(
                "%s%s%s  %s%s%s   %s%s%s",
                AppConfig.ANSI_GREEN, paddedName, AppConfig.ANSI_RESET,
                AppConfig.ANSI_BLUE, paddedBase, AppConfig.ANSI_RESET,
                AppConfig.ANSI_YELLOW, paddedMod, AppConfig.ANSI_RESET
        );
    }
}
