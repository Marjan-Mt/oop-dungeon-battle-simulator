package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Focused Heal is a magic spell that heals one ally.
 * It costs a medium amount of AP and a low amount of Energy.
 * The spell name uses a magic phrase from the config.
 * @author Marjan Motafeghizenoz
 */
public final class FocusedHeal extends BaseAbility {
    private final String magicalPhrase; // text used at the start of the spell name

    /**
     * Creates a new Focused Heal spell.
     * Uses preset AP and Energy costs and a magic phrase from config.
     */
    public FocusedHeal() {
        super(AppConfig.MEDIUM_AP_COST, AppConfig.LOW_ENERGY_COST);
        this.magicalPhrase = AppConfig.MAGICAL_PHRASE_4;
    }

    /** This is a magic ability */
    @Override
    public boolean isMagic() {
        return true;
    }

    /** This ability heals, not attacks */
    @Override
    public boolean isHeal() {
        return true;
    }

    /** Heals only one target */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_SINGLE_TARGET;
    }

    /**
     * Executes the healing spell. Calculates the actual healing power and applies it.
     *
     * @param baseValue the base healing power of the spell
     * @param targetEnemies true if targeting enemies, false if targeting allies (always false for healing)
     * @return true if the healing was successfully applied, false otherwise
     */
    @Override
    public boolean execute(final int baseValue, final boolean targetEnemies) {
        if (targetEnemies) {
            // Healing spells cannot target enemies
            return false;
        }
        int amount = baseValue * AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
        String abilityName = toString();
        // Always target allies (targetEnemies=false)
        return performAbility(abilityName, amount, getAmountOfTargets(), false);
    }

    /**
     * Returns the spell name with the magic phrase.
     *
     * @return a string like "Shazam: Focused Heal"
     */
    @Override
    public String toString() {
        return magicalPhrase + ": Focused Heal";
    }
}
