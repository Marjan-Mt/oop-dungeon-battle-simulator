package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Spray of Arrows is a physical attack that hits many enemies at once.
 * It costs the highest amount of Action Points and a lot of Energy.
 * This is not a magic spell and does not heal.
 *
 * @author Marjan Motafeghizenoz
 */
public final class SprayOfArrows extends BaseAbility {

    /**
     * Creates a new Spray of Arrows ability.
     * Uses highest AP and high Energy cost.
     */
    public SprayOfArrows() {
        super(AppConfig.HIGHEST_AP_COST, AppConfig.HIGH_ENERGY_COST);
    }

    /** This is not a magic ability */
    @Override
    public boolean isMagic() {
        return false;
    }

    /** This is not a healing ability */
    @Override
    public boolean isHeal() {
        return false;
    }

    /** This attack hits a group of enemies */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_GROUP_TARGET;
    }

    /**
     * Runs the attack and calculates the total damage.
     *
     * @param baseValue the power of the attack
     * @param targetEnemies true if enemies are the target
     * @return true if the attack worked
     */
    @Override
    public boolean execute(final int baseValue, final boolean targetEnemies) {
        int amount = baseValue * AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
        String abilityName = toString();
        return performAbility(abilityName, amount, getAmountOfTargets(), targetEnemies);
    }

    /** Returns the name of this ability */
    @Override
    public String toString() {
        return "Spray of Arrows";
    }
}
