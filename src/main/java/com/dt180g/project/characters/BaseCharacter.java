package com.dt180g.project.characters;

import com.dt180g.project.abilities.BaseAbility;
import com.dt180g.project.support.Randomizer;
import com.dt180g.project.support.AppConfig;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

import static com.dt180g.project.support.AppConfig.ACTIONS_PER_TURN;
import static com.dt180g.project.support.AppConfig.ROUND_RESET_AP;
import static com.dt180g.project.support.AppConfig.ROUND_RESET_ENERGY;

/**
 * Abstract base class representing a character in the game, including heroes and enemies.
 * This class encapsulates core character features such as statistics, equipment,
 * and abilities. It provides common functionality for managing action points, hit points,
 * energy levels, executing abilities during turns, and formatting character information.
 * Concrete subclasses must implement abstract methods to define specific character behavior,
 * including how turns are performed, how damage and healing are registered, and the character's name.
 *
 * @author Marjan Motafeghizenoz
 */
public abstract class BaseCharacter {

    /** Length of line used in formatted string output. */
    private static final int LINE_LENGTH = 50;

    /** Number of stats displayed per row in stats table. */
    private static final int NUM_STATS_PER_ROW = 3;

    /** Number of rows in stats table. */
    private static final int NUM_ROWS = 4;

    /** The stats object holding all statistics for this character. */
    private final CharacterStats characterStats;

    /** The equipment worn or carried by this character. */
    private final CharacterEquipment equipment;

    /** List of abilities the character can perform. */
    private final List<BaseAbility> abilities;

    /**
     * Constructs a new BaseCharacter with the specified character statistics.
     * Initializes an empty equipment set and an empty list of abilities.
     *
     * @param characterStats the CharacterStats instance associated with this character
     */
    protected BaseCharacter(final CharacterStats characterStats) {
        this.characterStats = characterStats;
        this.equipment = new CharacterEquipment();
        this.abilities = new ArrayList<>();
    }

    /**
     * Adds a list of abilities to this character's current abilities.
     *
     * @param abilityList the list of abilities to add
     */
    protected void addAbilities(final List<BaseAbility> abilityList) {
        abilities.addAll(abilityList);
    }

    /**
     * Retrieves the list of abilities this character possesses.
     *
     * @return the list of BaseAbility objects
     */
    public List<BaseAbility> getAbilities() {
        return abilities;
    }

    /**
     * Returns the CharacterStats object associated with this character.
     *
     * @return the character's statistics
     */
    public CharacterStats getCharacterStats() {
        return characterStats;
    }

    /**
     * Returns the CharacterEquipment associated with this character.
     *
     * @return the character's equipment
     */
    public CharacterEquipment getEquipment() {
        return equipment;
    }

    /**
     * Returns the current number of action points available for the character.
     *
     * @return current action points
     */
    public int getActionPoints() {
        return characterStats.getCurrentActionPoints();
    }

    /**
     * Returns the current hit points (health) of the character.
     *
     * @return current hit points
     */
    public int getHitPoints() {
        return characterStats.getCurrentHitPoints();
    }

    /**
     * Returns the current energy level of the character.
     *
     * @return current energy level
     */
    public int getEnergyLevel() {
        return characterStats.getCurrentEnergyLevel();
    }

    /**
     * Checks if the character is dead (hit points are zero or less).
     *
     * @return {@code true} if the character is dead, {@code false} otherwise
     */
    public boolean isDead() {
        return getHitPoints() <= 0;
    }

    /**
     * Returns a formatted string describing the character's turn information,
     * including label, name, action points, hit points, and energy level.
     *
     * @param label a prefix label for the turn info string
     * @return formatted turn information string
     */
    public String getTurnInformation(final String label) {
        return String.format("%s %s | %d AP | %d HP | %d Energy",
                label, getCharacterName(), getActionPoints(), getHitPoints(), getEnergyLevel());
    }

    /**
     * Randomly selects abilities to be performed during this turn,
     * up to a maximum defined by ACTIONS_PER_TURN.
     *
     * @return a queue of selected BaseAbility objects for execution
     */
    private Deque<BaseAbility> determineActions() {
        Deque<BaseAbility> actions = new ArrayDeque<>();
        int size = abilities.size();
        int actionsToPick = Math.min(ACTIONS_PER_TURN, size);

        for (int i = 0; i < actionsToPick; i++) {
            int index = Randomizer.INSTANCE.getRandomValue(size - 1);
            actions.add(abilities.get(index));
        }
        return actions;
    }

    /**
     * Executes the determined abilities if the character has enough action points and energy.
     * Adjusts the character's action points and energy level accordingly.
     *
     * @param targetEnemies {@code true} if abilities target enemies; {@code false} if targeting allies or self
     */
    public void executeActions(final boolean targetEnemies) {
        for (BaseAbility ability : determineActions()) {
            if (getActionPoints() >= ability.getActionPointCost()
                    && getEnergyLevel() >= ability.getEnergyCost()) {

                int basePower = ability.isMagic()
                        ? characterStats.getMagicPower()
                        : characterStats.getPhysicalPower();

                ability.execute(basePower, targetEnemies);
                characterStats.adjustActionPoints(-ability.getActionPointCost());
                characterStats.adjustEnergyLevel(-ability.getEnergyCost());
            }
        }
    }

    /**
     * Resets action points and energy level for the character at the start of a new round,
     * according to configured reset values.
     */
    public void roundReset() {
        characterStats.adjustActionPoints(ROUND_RESET_AP);
        characterStats.adjustEnergyLevel(ROUND_RESET_ENERGY);
    }

    /**
     * Abstract method defining the logic for the character's turn.
     * Subclasses must implement specific turn behavior here.
     */
    public abstract void doTurn();

    /**
     * Abstract method to get the character's display name.
     *
     * @return the character's name as a String
     */
    public abstract String getCharacterName();

    /**
     * Abstract method for registering damage dealt to the character.
     *
     * @param amount the amount of damage to apply
     * @param isMagic {@code true} if the damage is magical; {@code false} if physical
     * @return a list of integers representing damage effects or status
     */
    public abstract List<Integer> registerDamage(int amount, boolean isMagic);

    /**
     * Abstract method for registering healing applied to the character.
     *
     * @param amount the amount of healing to apply
     * @return the actual amount healed
     */
    public abstract int registerHealing(int amount);

    /**
     * Returns a formatted string representing the character's stats and equipment,
     * including a stats table with colored output for console display.
     *
     * @return a string representation of the character's stats and equipment
     */
    @Override
    public String toString() {
        String name = getCharacterName().toUpperCase();
        String line = "*".repeat(LINE_LENGTH);
        String centered = String.format("%" + ((LINE_LENGTH + name.length()) / 2) + "s", name);

        String[] statNames = {
                AppConfig.ATTRIBUTE_STRENGTH, AppConfig.TRAIT_VITALITY, AppConfig.COMBAT_STAT_ACTION_POINTS,
                AppConfig.ATTRIBUTE_DEXTERITY, AppConfig.TRAIT_ENERGY, AppConfig.COMBAT_STAT_PHYSICAL_POWER,
                AppConfig.ATTRIBUTE_INTELLIGENCE, AppConfig.TRAIT_ATTACK_RATE, AppConfig.COMBAT_STAT_MAGIC_POWER,
                AppConfig.ATTRIBUTE_WILLPOWER, AppConfig.TRAIT_DEFENSE_RATE, AppConfig.COMBAT_STAT_HEALING_POWER
        };

        StringBuilder sb = new StringBuilder();
        sb.append(AppConfig.ANSI_WHITE).append(centered).append("\n")
                .append(line).append(AppConfig.ANSI_RESET).append("\n")
                .append(AppConfig.ANSI_BLUE).append("STATISTICS").append(AppConfig.ANSI_RESET).append("\n");

        for (int i = 0; i < NUM_ROWS; i++) {
            String s1 = statNames[i * NUM_STATS_PER_ROW];
            String s2 = statNames[i * NUM_STATS_PER_ROW + 1];
            String s3 = statNames[i * NUM_STATS_PER_ROW + 2];

            String formattedRow = String.format(
                    "%s%-14s%s%4d %s%+3d%s  |  %s%-14s%s%4d %s%+3d%s  |  %s%-14s%s%4d %s%+3d%s",
                    AppConfig.ANSI_GREEN, s1, AppConfig.ANSI_BLUE, characterStats.getStatValue(s1), AppConfig.ANSI_YELLOW, characterStats.getStat(s1).getStaticModifier(), AppConfig.ANSI_RESET,
                    AppConfig.ANSI_GREEN, s2, AppConfig.ANSI_BLUE, characterStats.getStatValue(s2), AppConfig.ANSI_YELLOW, characterStats.getStat(s2).getStaticModifier(), AppConfig.ANSI_RESET,
                    AppConfig.ANSI_GREEN, s3, AppConfig.ANSI_BLUE, characterStats.getStatValue(s3), AppConfig.ANSI_YELLOW, characterStats.getStat(s3).getStaticModifier(), AppConfig.ANSI_RESET
            );
            sb.append(formattedRow).append("\n");
        }

        sb.append("\n").append(getEquipment());
        return sb.toString();
    }
}
