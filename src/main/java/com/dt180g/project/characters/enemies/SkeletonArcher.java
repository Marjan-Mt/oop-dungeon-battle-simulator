package com.dt180g.project.characters.enemies;

import com.dt180g.project.abilities.FocusedShot;
import com.dt180g.project.abilities.SprayOfArrows;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/**
 * Represents a Skeleton Archer enemy.
 * Equipped with bow and crossbow weapons.
 * Has special ranged attack abilities: FocusedShot and SprayOfArrows.
 *
 * @author Marjan Motafeghizenoz
 */
public final class SkeletonArcher extends BaseEnemy {

    /**
     * Constructs a Skeleton Archer with a unique number in the name,
     * assigns stats, equips appropriate ranged weapons,
     * and adds ranged attack abilities.
     *
     * @param number the unique number to distinguish multiple skeleton archers
     */
    public SkeletonArcher(final int number) {
        super(AppConfig.ENEMY_SKELETON_ARCHER + " " + number, AppConfig.ATTRIBUTE_VALUES_SKELETON_ARCHER);

        equipEnemy(List.of(AppConfig.WEAPON_BOW, AppConfig.WEAPON_CROSSBOW));

        addAbilities(List.of(
                new WeaponAttack(),
                new FocusedShot(),
                new SprayOfArrows()
        ));
    }
}
