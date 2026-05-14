package com.dt180g.project.characters.enemies;

import com.dt180g.project.abilities.HeavyAttack;
import com.dt180g.project.abilities.Whirlwind;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.gear.GearManager;
import com.dt180g.project.gear.Weapon;
import com.dt180g.project.stats.BaseStat;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/**
 * Skeleton Warrior enemy class.
 * Uses physical weapons and close-range abilities.
 * Prioritizes weapons that boost dexterity.
 * Equipped and given abilities on creation.
 * @author Marjan Motafeghizenoz
 */
public final class SkeletonWarrior extends BaseEnemy {

    /**
     * Constructs a new Skeleton Warrior enemy with a unique number.
     * Loads attribute values, equips appropriate weapons focusing on dexterity,
     * and adds melee abilities.
     *
     * @param sequenceNumber a unique number to distinguish this Skeleton Warrior
     */
    public SkeletonWarrior(final int sequenceNumber) {
        // Set enemy name and stat values
        super(AppConfig.ENEMY_SKELETON_WARRIOR + " " + sequenceNumber, AppConfig.ATTRIBUTE_VALUES_SKELETON_WARRIOR);

        var gear = getEquipment();
        var gearManager = GearManager.INSTANCE;

        // Allowed weapon types for this enemy
        List<String> weaponTypes = List.of(AppConfig.WEAPON_AXE, AppConfig.WEAPON_SWORD, AppConfig.WEAPON_SHIELD);

        // Try to equip one-handed weapons that boost dexterity
        while (gear.amountOfEmptyWeaponSlots() > 0) {
            Weapon selected = null;

            for (String type : weaponTypes) {
                List<Weapon> candidates = gearManager.getWeaponsOfType(type);
                selected = candidates.stream()
                        .filter(w -> w.getStat().getStatName().equals(AppConfig.ATTRIBUTE_DEXTERITY))
                        .findFirst()
                        .orElse(null);
                if (selected != null) break;
            }

            if (selected != null) {
                gear.addWeapon(selected);
                BaseStat stat = selected.getStat();
                getCharacterStats().adjustStatStaticModifier(stat.getStatName(), stat.getModifiedValue());
            } else {
                break;
            }
        }

        // If both hands are empty, try equipping a two-handed dexterity weapon
        if (gear.amountOfEmptyWeaponSlots() == 2) {
            Weapon twoHanded = null;

            for (String type : weaponTypes) {
                List<Weapon> candidates = gearManager.getWeaponsOfType(type);
                twoHanded = candidates.stream()
                        .filter(w -> w.isTwoHanded())
                        .filter(w -> w.getStat().getStatName().equals(AppConfig.ATTRIBUTE_DEXTERITY))
                        .findFirst()
                        .orElse(null);
                if (twoHanded != null) break;
            }

            if (twoHanded != null) {
                gear.addWeapon(twoHanded);
                BaseStat stat = twoHanded.getStat();
                getCharacterStats().adjustStatStaticModifier(stat.getStatName(), stat.getModifiedValue());
            }
        }

        // Add melee abilities
        addAbilities(List.of(
                new WeaponAttack(),
                new HeavyAttack(),
                new Whirlwind()
        ));
    }
}
