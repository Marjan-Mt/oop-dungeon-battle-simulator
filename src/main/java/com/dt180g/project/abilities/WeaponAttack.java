package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Basic Weapon Attack is a simple physical attack on one enemy.
 * It costs very little Action Points (AP) and uses no Energy.
 * This is not a magic spell and it does not heal.
 *
 * @author Marjan Motafeghizenoz
 */
public final class WeaponAttack extends BaseAbility {

    /**
     * Creates a new basic weapon attack.
     * Uses lowest AP cost and zero Energy.
     */
    public WeaponAttack() {
        super(AppConfig.LOWEST_AP_COST, 0);
    }

    /** This is not a magic attack */
    @Override
    public boolean isMagic() {
        return false;
    }

    /** This ability does not heal */
    @Override
    public boolean isHeal() {
        return false;
    }

    /** This ability hits only one target */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_SINGLE_TARGET;
    }

    /**
     * Runs the attack.
     *
     * @param baseValue the power of the attack
     * @param targetEnemies true = attack enemies, false = attack allies (normally true)
     * @return true if the attack was successful
     */
    @Override
    public boolean execute(final int baseValue, final boolean targetEnemies) {
        int amount = baseValue * AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
        String abilityName = toString();
        return performAbility(abilityName, amount, getAmountOfTargets(), targetEnemies);
    }

    /** Returns the name of this attack */
    @Override
    public String toString() {
        return "Basic Weapon Attack";
    }
}
