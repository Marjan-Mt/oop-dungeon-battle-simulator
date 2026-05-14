package com.dt180g.project.abilities;

import com.dt180g.project.GameEngine;

/**
 * This is the base class for all abilities in the game (like attacks or heals).
 * All abilities cost Action Points (AP) and/or Energy.
 * They can be used on enemies or heroes.
 * Subclasses must add more details and logic.
 *
 * @author Marjan Motafeghizenoz
 */
public abstract class BaseAbility {
    private final int actionPointCost;  // how much AP it costs to use this ability
    private final int energyCost;       // how much Energy it costs

    /**
     * Creates a new ability with specified Action Point and Energy cost.
     *
     * @param actionPointCost how much AP it uses
     * @param energyCost how much Energy it uses
     */
    protected BaseAbility(final int actionPointCost, final int energyCost) {
        this.actionPointCost = actionPointCost;
        this.energyCost = energyCost;
    }

    /**
     * Returns how much Action Points (AP) this ability costs.
     *
     * @return the AP cost
     */
    public int getActionPointCost() {
        return actionPointCost;
    }

    /**
     * Returns how much Energy this ability costs.
     *
     * @return the energy cost
     */
    public int getEnergyCost() {
        return energyCost;
    }

    /**
     * Tells if the ability is a magic spell.
     *
     * @return {@code true} if the ability is magic, {@code false} otherwise
     */
    public abstract boolean isMagic();

    /**
     * Tells if the ability heals someone.
     *
     * @return {@code true} if the ability is for healing, {@code false} otherwise
     */
    public abstract boolean isHeal();

    /**
     * Returns how many targets this ability can affect.
     *
     * @return the number of targets
     */
    public abstract int getAmountOfTargets();

    /**
     * This is the main method to execute the ability.
     * Subclasses must implement the logic for how it works.
     *
     * @param baseValue the main stat value used for the ability
     * @param targetEnemies {@code true} if targeting enemies, {@code false} if targeting allies
     * @return {@code true} if the ability was successful, {@code false} otherwise
     */
    public abstract boolean execute(final int baseValue, final boolean targetEnemies);

    /**
     * Constructs and sends an ability execution request to the game engine.
     *
     * @param abilityName the name of the ability
     * @param amount the effect amount (damage or healing)
     * @param targets the number of targets (1 or all)
     * @param targetEnemies {@code true} if the ability focuses on enemies; {@code false} for allies
     * @return {@code true} if the ability executed successfully; {@code false} otherwise
     */
    protected boolean performAbility(final String abilityName, final int amount, final int targets, final boolean targetEnemies) {
        String log = abilityName + String.format(" (-%d AP, -%d Energy)", getActionPointCost(), getEnergyCost());
        AbilityInfo info = new AbilityInfo(log, targets, amount, targetEnemies, isMagic(), isHeal());
        return GameEngine.INSTANCE.characterAttack(info);
    }

    /**
     * Returns the name or description of the ability.
     *
     * @return the name or description of the ability
     */
    @Override
    public abstract String toString();
}
