package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.HeavyAttack;
import com.dt180g.project.abilities.Whirlwind;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/**
 * Warrior hero class.
 * Strong in close combat.
 * Equipped with abilities and gear on creation.
 *
 * @author Marjan Motafeghizenoz
 */
public final class Warrior extends BaseHero {

    /**
     * Constructs a new Warrior hero.
     * Sets the hero's name, loads warrior-specific attribute values,
     * equips gear, and adds warrior-specific abilities.
     *
     * @param name the hero's base name (without "The Warrior" title)
     */
    public Warrior(final String name) {
        // Full name and attributes for warrior
        super(name + " The " + AppConfig.HERO_WARRIOR, AppConfig.ATTRIBUTE_VALUES_WARRIOR_HERO);

        // Equip warrior-specific gear
        equipHero(Warrior.class);

        // Add warrior abilities
        addAbilities(List.of(
                new HeavyAttack(),
                new Whirlwind(),
                new WeaponAttack()
        ));
    }
}
