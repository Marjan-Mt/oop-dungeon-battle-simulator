package com.dt180g.project.characters.enemies;

import com.dt180g.project.abilities.*;
import com.dt180g.project.stats.Trait;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/**
 * Represents the Lich Lord enemy (boss).
 * Equipped with weapons and special abilities.
 * @author Marjan Motafeghizenoz
 */
public final class LichLord extends BaseEnemy {

    /**
     * Constructs the Lich Lord with preset values.
     * Includes boosted HP and full ability loadout.
     */
    public LichLord() {
        // Set name and stats from config
        super(AppConfig.ENEMY_LICH_LORD, AppConfig.ATTRIBUTE_VALUES_LICH_LORD);

        // Equip with specific weapon types
        equipEnemy(List.of(AppConfig.WEAPON_AXE, AppConfig.WEAPON_SWORD, AppConfig.WEAPON_SHIELD));

        // Increase base HP using boss multiplier
        Trait vitality = (Trait) getCharacterStats().getStat(AppConfig.TRAIT_VITALITY);
        int bonus = vitality.getBaseValue() * AppConfig.BOSS_HEALTH_MULTIPLIER;
        vitality.adjustStaticModifier(bonus);

        // Add all boss abilities
        addAbilities(List.of(
                new WeaponAttack(),
                new HeavyAttack(),
                new Whirlwind(),
                new FocusedHeal(),
                new ElementalBolt(AppConfig.ELEMENT_FIRE),
                new ElementalBlast(AppConfig.ELEMENT_FIRE)
        ));
    }
}
