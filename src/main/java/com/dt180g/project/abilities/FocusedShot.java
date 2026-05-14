package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Focused Shot is a physical attack that hits one enemy from a distance.
 * It costs medium Action Points and low Energy.
 * It is not magic and does not heal.
 *
 * @author Marjan Motafeghizenoz
 */
public final class FocusedShot extends BaseAbility {

    /**
     * Create a Focused Shot ability with its costs.
     */
    public FocusedShot() {
        super(AppConfig.MEDIUM_AP_COST, AppConfig.LOW_ENERGY_COST);
    }

    /** This is not a magic spell */
    @Override
    public boolean isMagic() {
        return false;
    }

    /** This is not a healing ability */
    @Override
    public boolean isHeal() {
        return false;
    }

    /** Only one target is hit */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_SINGLE_TARGET;
    }

    /**
     * Run the attack logic.
     *
     * @param baseValue power of the attack
     * @param targetEnemies true if enemy is the target
     * @return true if attack worked
     */
    @Override
    public boolean execute(final int baseValue, final boolean targetEnemies) {
        int amount = baseValue * AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
        String abilityName = toString();
        return performAbility(abilityName, amount, getAmountOfTargets(), targetEnemies);
    }

    /**
     * Returns the name of the ability.
     *
     * @return "Focused Shot"
     */
    @Override
    public String toString() {
        return "Focused Shot";
    }
}
