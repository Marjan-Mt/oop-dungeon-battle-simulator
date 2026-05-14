package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Heavy Attack is a strong physical ability that hits one target.
 * It uses medium Action Points and low Energy.
 * This is not magic and does not heal.
 *
 * @author Marjan Motafeghizenoz
 */
public final class HeavyAttack extends BaseAbility {

    /**
     * Creates a new Heavy Attack ability.
     * Sets the correct AP and Energy cost from the config.
     */
    public HeavyAttack() {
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

    /** Hits only one target */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_SINGLE_TARGET;
    }

    /**
     * Runs the attack.
     *
     * @param baseValue how strong the attack is
     * @param targetEnemies true = attack enemies, false = attack allies (usually true)
     * @return true if the attack was successful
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
        return "Heavy Attack";
    }
}
