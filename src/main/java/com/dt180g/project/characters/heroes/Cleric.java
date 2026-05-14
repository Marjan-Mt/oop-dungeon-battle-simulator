package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.FocusedHeal;
import com.dt180g.project.abilities.GroupHeal;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/**
 * Cleric hero class.
 * Uses healing magic to support the team.
 * Equipped with abilities and gear on creation.
 *
 * @author Marjan Motafeghizenoz
 */
public final class Cleric extends BaseHero {

    /**
     * Constructs a new Cleric hero.
     * Sets the hero's name, loads cleric-specific attribute values,
     * equips gear, and adds cleric-specific abilities.
     *
     * @param name the hero's base name (without "The Cleric" title)
     */
    public Cleric(final String name) {
        // Set full hero name and use cleric attribute values
        super(name + " The " + AppConfig.HERO_CLERIC, AppConfig.ATTRIBUTE_VALUES_CLERIC_HERO);

        // Equip random gear
        equipHero(Cleric.class);

        // Add cleric abilities
        addAbilities(List.of(
                new FocusedHeal(),
                new GroupHeal(),
                new WeaponAttack()
        ));
    }
}
