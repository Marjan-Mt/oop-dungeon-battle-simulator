package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Elemental Blast is a strong magic attack that hits all enemies.
 * It uses a lot of AP and Energy.
 * The type of magic (like Fire, Ice, etc.) is given when creating it.
 *
 * @author Marjan Motafeghizenoz
 */
public final class ElementalBlast extends BaseAbility {
    private final String element; // the type of element (e.g., "Fire", "Ice")

    /**
     * Creates a new Elemental Blast ability.
     *
     * @param element the name of the magic element
     */
    public ElementalBlast(final String element) {
        super(AppConfig.HIGHEST_AP_COST, AppConfig.HIGH_ENERGY_COST); // uses a lot of power
        this.element = element;
    }

    /** This is a magic spell */
    @Override
    public boolean isMagic() {
        return true;
    }

    /** This ability does not heal */
    @Override
    public boolean isHeal() {
        return false;
    }

    /** Hits multiple targets (like all enemies) */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_GROUP_TARGET;
    }

    /**
     * Runs the ability logic.
     * Calculates damage and sends info to the game engine.
     *
     * @param baseValue basic strength of the attack
     * @param targetEnemies true if used on enemies
     * @return true if the attack worked
     */
    @Override
    public boolean execute(final int baseValue, final boolean targetEnemies) {
        int amount = baseValue * AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
        String abilityName = toString(); // استفاده از toString به عنوان نام
        return performAbility(abilityName, amount, getAmountOfTargets(), targetEnemies);
    }

    /**
     * Returns a string with the magical phrase and the element name.
     *
     * @return a string like "Abracadabra: Fire Blast"
     */
    @Override
    public String toString() {
        return AppConfig.MAGICAL_PHRASE_1 + ": " + element + " Blast";
    }
}
