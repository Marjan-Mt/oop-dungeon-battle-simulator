package com.dt180g.project.characters.enemies;

import com.dt180g.project.GameEngine;
import com.dt180g.project.characters.BaseCharacter;
import com.dt180g.project.characters.CharacterEquipment;
import com.dt180g.project.characters.CharacterStats;
import com.dt180g.project.gear.GearManager;
import com.dt180g.project.gear.Weapon;
import com.dt180g.project.stats.BaseStat;
import com.dt180g.project.support.ActivityLogger;

import java.util.List;

import static com.dt180g.project.support.AppConfig.CHARACTER_TYPE_ENEMY;

/**
 * Base class for all enemy characters.
 * Handles name, stats, weapon setup, and combat actions.
 * Subclasses should extend this for specific enemy types.
 *
 * @author Marjan Motafeghizenoz
 */
public abstract class BaseEnemy extends BaseCharacter {
    private static final int EMPTY_SLOT_THRESHOLD = 0;
    private static final int ALL_SLOTS_EMPTY = 2;
    private static final int GAME_EXIT_CODE = 0;

    private final String characterName;

    /**
     * Constructs a new enemy with the given name and attribute values.
     *
     * @param name the enemy's name
     * @param attributeValues list of attribute values for stats initialization
     */
    public BaseEnemy(final String name, final List<Integer> attributeValues) {
        super(new CharacterStats(attributeValues));
        this.characterName = name;
    }

    /**
     * Equips the enemy with weapons based on allowed weapon types.
     * Attempts to fill empty weapon slots with one-handed weapons first,
     * and if both slots are empty, tries to equip a two-handed weapon.
     * Applies weapon stat bonuses to the enemy's stats.
     *
     * @param weaponTypes list of allowed weapon types for this enemy
     */
    public void equipEnemy(final List<String> weaponTypes) {
        CharacterEquipment gear = getEquipment();

        while (gear.amountOfEmptyWeaponSlots() > EMPTY_SLOT_THRESHOLD) {
            var weapon = GearManager.INSTANCE.getRandomOneHandedWeapon(weaponTypes);
            if (weapon != null) {
                gear.addWeapon(weapon);
            } else {
                break;
            }
        }

        if (gear.amountOfEmptyWeaponSlots() == ALL_SLOTS_EMPTY) {
            var weapon = GearManager.INSTANCE.getRandomWeapon(weaponTypes);
            if (weapon != null && weapon.isTwoHanded()) {
                gear.addWeapon(weapon);
            }
        }

        for (Weapon w : gear.getWeapons()) {
            BaseStat stat = w.getStat();
            getCharacterStats().adjustStatStaticModifier(stat.getStatName(), stat.getModifiedValue());
        }
    }

    /**
     * Returns the name of this enemy character.
     *
     * @return the enemy's name
     */
    @Override
    public String getCharacterName() {
        return characterName;
    }

    /**
     * Executes the enemy's turn if alive.
     * Logs turn information, executes enemy actions,
     * and terminates the game if no heroes remain.
     */
    @Override
    public void doTurn() {
        if (isDead()) return;

        ActivityLogger.INSTANCE.logTurnInfo(getTurnInformation(""));

        executeActions(false);
    }

    /**
     * Applies healing to the enemy and returns the updated hit points.
     *
     * @param amount the healing amount to apply
     * @return the enemy's updated hit points after healing
     */
    @Override
    public int registerHealing(final int amount) {
        getCharacterStats().adjustHitPoints(amount);
        return getHitPoints();
    }

    /**
     * Applies incoming damage to the enemy.
     * Calculates damage absorbed based on defense or magic power,
     * adjusts hit points accordingly, and returns absorbed and taken damage.
     *
     * @param amount the total damage incoming
     * @param isMagic true if damage is magical, false if physical
     * @return a list containing two integers: [absorbed damage, damage taken]
     */
    @Override
    public List<Integer> registerDamage(final int amount, final boolean isMagic) {
        int defense = isMagic
                ? getCharacterStats().getMagicPower()
                : getCharacterStats().getDefenceRate();
        int absorbed = Math.min(defense, amount);
        int taken = amount - absorbed;
        getCharacterStats().adjustHitPoints(-taken);
        return List.of(absorbed, taken);
    }
}
