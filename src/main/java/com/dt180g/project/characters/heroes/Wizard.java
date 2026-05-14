package com.dt180g.project.characters.heroes;

import com.dt180g.project.abilities.ElementalBlast;
import com.dt180g.project.abilities.ElementalBolt;
import com.dt180g.project.abilities.WeaponAttack;
import com.dt180g.project.support.AppConfig;

import java.util.List;

/**
 * Wizard hero class.
 * Masters all types of elemental magic.
 * Equipped with gear and full range of abilities on creation.
 *
 * @author Marjan Motafeghizenoz
 */
public final class Wizard extends BaseHero {

    /**
     * Constructs a new Wizard hero.
     * Sets the hero's name, loads wizard-specific attribute values,
     * equips gear, and adds wizard-specific abilities (elemental magic and basic attack).
     *
     * @param name the hero's base name (without "The Wizard" title)
     */
    public Wizard(final String name) {
        // Full name and attributes for wizard
        super(name + " The " + AppConfig.HERO_WIZARD, AppConfig.ATTRIBUTE_VALUES_WIZARD_HERO);

        // Equip wizard-specific gear
        equipHero(Wizard.class);

        // Add elemental magic and basic attack abilities
        addAbilities(List.of(
                new ElementalBolt(AppConfig.ELEMENT_FIRE),
                new ElementalBolt(AppConfig.ELEMENT_ICE),
                new ElementalBolt(AppConfig.ELEMENT_AIR),
                new ElementalBlast(AppConfig.ELEMENT_FIRE),
                new ElementalBlast(AppConfig.ELEMENT_ICE),
                new ElementalBlast(AppConfig.ELEMENT_AIR),
                new WeaponAttack()
        ));
    }
}
