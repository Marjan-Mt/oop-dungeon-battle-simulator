package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.FocusedShot;
import com.dt180g.project.abilities.SprayOfArrows;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/**
 * Ranger hero class.
 * Specializes in long-range physical attacks.
 * Equipped with abilities and gear on creation.
 *
 * @author Marjan Motafeghizenoz
 */
public final class Ranger extends BaseHero {

    /**
     * Constructs a new Ranger hero.
     * Sets the hero's name, loads ranger-specific attribute values,
     * equips gear, and adds ranger-specific abilities.
     *
     * @param name the hero's base name (without "The Ranger" title)
     */
    public Ranger(final String name) {
        super(name + " The " + AppConfig.HERO_RANGER, AppConfig.ATTRIBUTE_VALUES_RANGER_HERO);
        equipHero(Ranger.class);
        addAbilities(List.of(
                new FocusedShot(),
                new SprayOfArrows(),
                new WeaponAttack()
        ));
    }
}
