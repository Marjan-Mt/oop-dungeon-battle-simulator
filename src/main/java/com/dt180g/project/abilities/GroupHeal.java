package com.dt180g.project.abilities;

import com.dt180g.project.support.AppConfig;

/**
 * Group Heal is a magic spell that heals all friendly characters.
 * It uses the most Action Points (AP) and a lot of Energy.
 * The spell name starts with a magic phrase from the config.
 *
 * @author Marjan Motafeghizenoz
 */
public final class GroupHeal extends BaseAbility {
    private final String magicalGroupHeal; // the magic phrase used in the spell name

    /**
     * Creates a new Group Heal spell.
     * Uses the highest AP and high Energy cost.
     */
    public GroupHeal() {
        super(AppConfig.HIGHEST_AP_COST, AppConfig.HIGH_ENERGY_COST);
        this.magicalGroupHeal = AppConfig.MAGICAL_PHRASE_3;
    }

    /** This is a magic ability */
    @Override
    public boolean isMagic() {
        return true;
    }

    /** This ability heals characters */
    @Override
    public boolean isHeal() {
        return true;
    }

    /** Heals multiple targets (a group) */
    @Override
    public int getAmountOfTargets() {
        return AppConfig.ABILITY_GROUP_TARGET;
    }

    /**
     * Runs the healing ability.
     * It calculates the healing strength and applies it to allies.
     * If mistakenly called with targetEnemies=true, it returns false and does not apply healing.
     *
     * @param baseValue the base healing power
     * @param targetEnemies true if targeting enemies, false if targeting allies (should always be false for healing)
     * @return true if healing was successfully applied, false otherwise
     */
    @Override
    public boolean execute(final int baseValue, final boolean targetEnemies) {
        if (targetEnemies) {
            // Healing abilities should never target enemies
            return false;
        }
        int amount = baseValue * AppConfig.SINGLE_TARGET_ABILITY_MULTIPLIER;
        String abilityName = toString();
        // Use the new signature of performAbility
        return performAbility(abilityName, amount, getAmountOfTargets(), false);
    }

    /** Returns the spell name */
    @Override
    public String toString() {
        return magicalGroupHeal + ": Group Heal";
    }
}
