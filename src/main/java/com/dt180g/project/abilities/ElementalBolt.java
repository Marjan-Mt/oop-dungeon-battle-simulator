package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Elemental Bolt is a magic attack that hits one target.
 * It uses a medium amount of AP and a small amount of Energy.
 * The element (like Fire, Ice, etc.) shows up in the spell name.
 *
 * @author Marjan Motafeghizenoz
 */
public final class ElementalBolt extends BaseAbility {
    private final String element; // the magic type (e.g., "Fire", "Ice")

    /**
     * Makes a new Elemental Bolt spell.
     *
     * @param element the name of the element
     */
    public ElementalBolt(final String element) {
        super(AppConfig.MEDIUM_AP_COST, AppConfig.LOW_ENERGY_COST);
        this.element = element;
    }

    /** This is a magic spell */
    @Override
    public boolean isMagic() {
        return true;
    }

    /** This is not a healing spell */
    @Override
    public boolean isHeal() {
        return false;
    }

    /** This spell only hits one target */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_SINGLE_TARGET;
    }

    /**
     * Runs the spell. Calculates how strong it is and applies it.
     *
     * @param baseValue basic power of the spell
     * @param targetEnemies true = attack enemies, false = attack allies (normally true for attack)
     * @return true if the attack was successfully applied
     */
    @Override
    public boolean execute(final int baseValue, final boolean targetEnemies) {
        int amount = baseValue * AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
        String abilityName = toString();
        return performAbility(abilityName, amount, getAmountOfTargets(), targetEnemies);
    }

    /**
     * Returns the spell's name with the element included.
     *
     * @return a string
     */
    @Override
    public String toString() {
        return AppConfig.MAGICAL_PHRASE_2 + ": " + element + " Bolt";
    }
}
