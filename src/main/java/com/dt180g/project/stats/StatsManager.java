package com.dt180g.project.stats;

import com.dt180g.project.support.AppConfig;
import com.dt180g.project.support.Randomizer;

import java.util.List;

/**
 * Singleton class that manages all stat names used in the game.

 * Provides centralized access to attribute, trait, and combat stat names
 * defined in {@link AppConfig}. Also supports random selection of attribute
 * and trait names for use in character generation or other randomization needs.
 * Implemented as an eager singleton accessible globally via {@link #INSTANCE}.
 * @author Marjan Motafeghizenoz
 */
public final class StatsManager {

    /** The singleton instance of the StatsManager class. */
    public static final StatsManager INSTANCE = new StatsManager();

    /** Immutable list of all attribute names from AppConfig. */
    private final List<String> attributeNames = List.of(
            AppConfig.ATTRIBUTE_STRENGTH,
            AppConfig.ATTRIBUTE_DEXTERITY,
            AppConfig.ATTRIBUTE_INTELLIGENCE,
            AppConfig.ATTRIBUTE_WILLPOWER
    );

    /** Immutable list of all trait names from AppConfig. */
    private final List<String> traitNames = List.of(
            AppConfig.TRAIT_VITALITY,
            AppConfig.TRAIT_ENERGY,
            AppConfig.TRAIT_ATTACK_RATE,
            AppConfig.TRAIT_DEFENSE_RATE
    );

    /** Immutable list of all combat stat names from AppConfig. */
    private final List<String> combatStatNames = List.of(
            AppConfig.COMBAT_STAT_ACTION_POINTS,
            AppConfig.COMBAT_STAT_PHYSICAL_POWER,
            AppConfig.COMBAT_STAT_MAGIC_POWER,
            AppConfig.COMBAT_STAT_HEALING_POWER
    );

    /**
     * Private constructor to prevent instantiation from outside,
     * ensuring singleton pattern.
     */
    private StatsManager() {}

    /**
     * Returns a randomly selected attribute name from the available list.
     *
     * @return a random attribute name
     */
    public String getRandomAttributeName() {
        return attributeNames.get(Randomizer.INSTANCE.getRandomValue(attributeNames.size() - 1));
    }

    /**
     * Returns a randomly selected trait name from the available list.
     *
     * @return a random trait name
     */
    public String getRandomTraitName() {
        return traitNames.get(Randomizer.INSTANCE.getRandomValue(traitNames.size() - 1));
    }

    /**
     * Returns the full list of attribute names managed by this class.
     *
     * @return immutable list of attribute names
     */
    public List<String> getAttributeNames() {
        return attributeNames;
    }

    /**
     * Returns the full list of trait names managed by this class.
     *
     * @return immutable list of trait names
     */
    public List<String> getTraitNames() {
        return traitNames;
    }

    /**
     * Returns the full list of combat stat names managed by this class.
     *
     * @return immutable list of combat stat names
     */
    public List<String> getCombatStatNames() {
        return combatStatNames;
    }
}
