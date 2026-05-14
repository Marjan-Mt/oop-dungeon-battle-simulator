package com.dt180g.project.characters.enemies;

import com.dt180g.project.abilities.*;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/**
 * Skeleton mage enemy class.
 * Uses magic weapons and elemental abilities.
 * @author Marjan Motafeghizenoz
 */
public final class SkeletonMage extends BaseEnemy {

    /**
     * Construct a skeleton mage with given sequence number.
     * @param number the enemy index
     */
    public SkeletonMage(final int number) {
        // Set enemy name and stats
        super(AppConfig.ENEMY_SKELETON_MAGE + " " + number, AppConfig.ATTRIBUTE_VALUES_SKELETON_MAGE);

        // Equip with staff or wand
        equipEnemy(List.of(AppConfig.WEAPON_STAFF, AppConfig.WEAPON_WAND));

        // Add elemental magic and basic attack abilities
        addAbilities(List.of(
                new WeaponAttack(),
                new ElementalBolt(AppConfig.ELEMENT_FIRE),
                new ElementalBlast(AppConfig.ELEMENT_FIRE),
                new ElementalBolt(AppConfig.ELEMENT_ICE),
                new ElementalBlast(AppConfig.ELEMENT_ICE),
                new ElementalBolt(AppConfig.ELEMENT_AIR),
                new ElementalBlast(AppConfig.ELEMENT_AIR)
        ));
    }
}
