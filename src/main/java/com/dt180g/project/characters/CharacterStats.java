package com.dt180g.project.characters;

import com.dt180g.project.stats.*;
import com.dt180g.project.support.AppConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Holds all stats for a character.
 * Provides methods to retrieve and adjust different stat values,
 * such as attributes, traits, and combat stats.
 * Used to manage a character's core statistics during gameplay.
 *
 * @author Marjan Motafeghizenoz
 */
public class CharacterStats {
    /** Stores all stats using their name as key. */
    private final Map<String, BaseStat> stats = new HashMap<>();

    /**
     * Initializes the character's stats using a list of attribute base values.
     * Automatically adds attributes, traits, and combat stats.
     *
     * @param attributeBases list of base values for attributes
     */
    public CharacterStats(List<Integer> attributeBases) {
        List<String> attrNames = StatsManager.INSTANCE.getAttributeNames();

        // Add attribute stats with scaled base values
        for (int i = 0; i < attrNames.size(); i++) {
            int scaled = attributeBases.get(i) * AppConfig.ATTRIBUTE_BASE_VALUE;
            stats.put(attrNames.get(i), new Attribute(attrNames.get(i), scaled));
        }

        // Add trait stats with fixed base values
        stats.put(AppConfig.TRAIT_VITALITY, new Trait(AppConfig.TRAIT_VITALITY, AppConfig.TRAIT_VITALITY_BASE_VALUE));
        stats.put(AppConfig.TRAIT_ENERGY, new Trait(AppConfig.TRAIT_ENERGY, AppConfig.TRAIT_ENERGY_BASE_VALUE));
        stats.put(AppConfig.TRAIT_ATTACK_RATE, new Trait(AppConfig.TRAIT_ATTACK_RATE, AppConfig.TRAIT_ATTACK_RATE_BASE_VALUE));
        stats.put(AppConfig.TRAIT_DEFENSE_RATE, new Trait(AppConfig.TRAIT_DEFENSE_RATE, AppConfig.TRAIT_DEFENCE_RATE_BASE_VALUE));

        // Add combat stats based on attributes and attack rate
        BaseStat attackRate = stats.get(AppConfig.TRAIT_ATTACK_RATE);
        stats.put(AppConfig.COMBAT_STAT_ACTION_POINTS,
                new CombatStat(AppConfig.COMBAT_STAT_ACTION_POINTS, stats.get(AppConfig.ATTRIBUTE_DEXTERITY), attackRate));
        stats.put(AppConfig.COMBAT_STAT_PHYSICAL_POWER,
                new CombatStat(AppConfig.COMBAT_STAT_PHYSICAL_POWER, stats.get(AppConfig.ATTRIBUTE_STRENGTH), attackRate));
        stats.put(AppConfig.COMBAT_STAT_MAGIC_POWER,
                new CombatStat(AppConfig.COMBAT_STAT_MAGIC_POWER, stats.get(AppConfig.ATTRIBUTE_INTELLIGENCE), attackRate));
        stats.put(AppConfig.COMBAT_STAT_HEALING_POWER,
                new CombatStat(AppConfig.COMBAT_STAT_HEALING_POWER, stats.get(AppConfig.ATTRIBUTE_WILLPOWER), attackRate));
    }

    /**
     * Gets a stat object by its name.
     *
     * @param name the name of the stat
     * @return the corresponding BaseStat object
     */
    public BaseStat getStat(String name) {
        return stats.get(name);
    }

    /**
     * Gets the final modified value of a stat.
     *
     * @param name the name of the stat
     * @return the stat's modified value
     */
    public int getStatValue(String name) {
        return getStat(name).getModifiedValue();
    }

    /**
     * Gets the total action points (base + static modifier).
     *
     * @return total action points
     */
    public int getTotalActionPoints() {
        BaseStat s = getStat(AppConfig.COMBAT_STAT_ACTION_POINTS);
        return s.getBaseValue() + s.getStaticModifier();
    }

    /**
     * Gets the current action points, including dynamic changes.
     *
     * @return current action points
     */
    public int getCurrentActionPoints() {
        return getStat(AppConfig.COMBAT_STAT_ACTION_POINTS).getModifiedValue();
    }

    /**
     * Gets the total hit points (base + static modifier).
     *
     * @return total hit points
     */
    public int getTotalHitPoints() {
        BaseStat s = getStat(AppConfig.TRAIT_VITALITY);
        return s.getBaseValue() + s.getStaticModifier();
    }

    /**
     * Gets the current hit points, including dynamic changes.
     *
     * @return current hit points
     */
    public int getCurrentHitPoints() {
        return getStat(AppConfig.TRAIT_VITALITY).getModifiedValue();
    }

    /**
     * Gets the total energy level (base + static modifier).
     *
     * @return total energy level
     */
    public int getTotalEnergyLevel() {
        BaseStat s = getStat(AppConfig.TRAIT_ENERGY);
        return s.getBaseValue() + s.getStaticModifier();
    }

    /**
     * Gets the current energy level, including dynamic changes.
     *
     * @return current energy level
     */
    public int getCurrentEnergyLevel() {
        return getStat(AppConfig.TRAIT_ENERGY).getModifiedValue();
    }

    /**
     * Gets the defense rate stat value.
     *
     * @return defense rate
     */
    public int getDefenceRate() {
        return getStat(AppConfig.TRAIT_DEFENSE_RATE).getModifiedValue();
    }

    /**
     * Gets the attack rate stat value.
     *
     * @return attack rate
     */
    public int getAttackRate() {
        return getStat(AppConfig.TRAIT_ATTACK_RATE).getModifiedValue();
    }

    /**
     * Gets the physical power stat value.
     *
     * @return physical power
     */
    public int getPhysicalPower() {
        return getStat(AppConfig.COMBAT_STAT_PHYSICAL_POWER).getModifiedValue();
    }

    /**
     * Gets the magic power stat value.
     *
     * @return magic power
     */
    public int getMagicPower() {
        return getStat(AppConfig.COMBAT_STAT_MAGIC_POWER).getModifiedValue();
    }

    /**
     * Gets the healing power stat value.
     *
     * @return healing power
     */
    public int getHealingPower() {
        return getStat(AppConfig.COMBAT_STAT_HEALING_POWER).getModifiedValue();
    }

    /**
     * Adjusts the dynamic modifier of action points.
     *
     * @param amount the amount to adjust
     */
    public void adjustActionPoints(int amount) {
        getStat(AppConfig.COMBAT_STAT_ACTION_POINTS).adjustDynamicModifier(amount);
    }

    /**
     * Adjusts the dynamic modifier of hit points.
     *
     * @param amount the amount to adjust
     */
    public void adjustHitPoints(int amount) {
        getStat(AppConfig.TRAIT_VITALITY).adjustDynamicModifier(amount);
    }

    /**
     * Adjusts the dynamic modifier of energy level.
     *
     * @param amount the amount to adjust
     */
    public void adjustEnergyLevel(int amount) {
        getStat(AppConfig.TRAIT_ENERGY).adjustDynamicModifier(amount);
    }

    /**
     * Adjusts the static modifier of a specific stat.
     *
     * @param name the name of the stat
     * @param amount the amount to adjust
     */
    public void adjustStatStaticModifier(String name, int amount) {
        getStat(name).adjustStaticModifier(amount);
    }

    /**
     * Adjusts the dynamic modifier of a specific stat.
     *
     * @param name the name of the stat
     * @param amount the amount to adjust
     */
    public void adjustStatDynamicModifier(String name, int amount) {
        getStat(name).adjustDynamicModifier(amount);
    }

    /**
     * Resets the dynamic modifier of action points.
     */
    public void resetActionPoints() {
        getStat(AppConfig.COMBAT_STAT_ACTION_POINTS).resetDynamicModifier();
    }

    /**
     * Resets the dynamic modifier of hit points.
     */
    public void resetHitPoints() {
        getStat(AppConfig.TRAIT_VITALITY).resetDynamicModifier();
    }

    /**
     * Resets the dynamic modifier of energy level.
     */
    public void resetEnergyLevel() {
        getStat(AppConfig.TRAIT_ENERGY).resetDynamicModifier();
    }

    /**
     * Prints all stats in a 3-column layout for console display.
     *
     * @return formatted string of all stats
     */
    @Override
    public String toString() {
        List<String> lines = stats.values().stream()
                .map(BaseStat::toString)
                .toList();

        StringBuilder sb = new StringBuilder();

        int total = lines.size();
        int columns = 3;
        int rows = (int) Math.ceil(total / (double) columns);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                int index = i + j * rows;
                if (index < total) {
                    sb.append(String.format("%-40s", lines.get(index)));
                    if (j < columns - 1) {
                        sb.append(" | ");
                    }
                }
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}

