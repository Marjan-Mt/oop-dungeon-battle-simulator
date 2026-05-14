package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Whirlwind is a strong physical group attack.
 * It hits all enemies at once.
 * This ability uses the most AP and a lot of Energy.
 * It is not a magic spell and does not heal.
 *
 * @author Marjan Motafeghizenoz
 */
public final class Whirlwind extends BaseAbility {

    /**
     * Creates a new Whirlwind ability.
     * Uses highest AP and high Energy.
     */
    public Whirlwind() {
        super(AppConfig.HIGHEST_AP_COST, AppConfig.HIGH_ENERGY_COST);
    }

    /** This is not a magic ability */
    @Override
    public boolean isMagic() {
        return false;
    }

    /** This ability does not heal */
    @Override
    public boolean isHeal() {
        return false;
    }

    /** This ability targets a group of enemies */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_GROUP_TARGET;
    }

    /**
     * Runs the attack logic.
     *
     * @param baseValue power of the attack
     * @param targetEnemies true if hitting enemies
     * @return true if the attack worked
     */
    @Override
    public boolean execute(final int baseValue, final boolean targetEnemies) {
        int amount = baseValue * AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
        String abilityName = toString();
        return performAbility(abilityName, amount, getAmountOfTargets(), targetEnemies);
    }

    /** Returns the name of the ability */
    @Override
    public String toString() {
        return "Whirlwind";
    }
}
