package com.dt180g.project.gear;

import com.dt180g.project.characters.heroes.Cleric;
import com.dt180g.project.characters.heroes.Ranger;
import com.dt180g.project.characters.heroes.Warrior;
import com.dt180g.project.characters.heroes.Wizard;
import com.dt180g.project.stats.Attribute;
import com.dt180g.project.stats.BaseStat;
import com.dt180g.project.stats.StatsManager;
import com.dt180g.project.support.AppConfig;
import com.dt180g.project.support.Randomizer;

import java.util.ArrayList;
import java.util.Map;

/**
 * Weapon is a gear item used to attack.
 * Each weapon has a damage value, a wield type (one or two-handed),
 * and gives a bonus to a random attribute (like Strength).
 * Only certain character classes can use each weapon.
 *
 * @author Marjan Motafeghizenoz
 */
public final class Weapon extends BaseGear {
    private final int damage;            // how strong the weapon is
    private final String wield;          // "one-handed" or "two-handed"
    private final Attribute attribute;   // the attribute this weapon boosts
    private static final int DAMAGE_MIN_VALUE = 1;

    /**
     * Constructs a new weapon from input data (usually from a JSON file).
     * Initializes the weapon's type, name, wield type, damage,
     * allowed classes, and assigns a random attribute bonus.
     *
     * @param data map with weapon properties (name, type, damage, restriction, etc.)
     * @throws IllegalArgumentException if a class restriction is unknown
     */
    public Weapon(final Map<String, String> data) {
        super(
                data.get("type"),
                data.get("name"),
                new ArrayList<>() {{
                    for (String name : data.get("restriction").split(",")) {
                        switch (name.trim()) {
                            case AppConfig.HERO_WARRIOR -> add(Warrior.class);
                            case AppConfig.HERO_RANGER  -> add(Ranger.class);
                            case AppConfig.HERO_WIZARD  -> add(Wizard.class);
                            case AppConfig.HERO_CLERIC  -> add(Cleric.class);
                            default -> throw new IllegalArgumentException("Unknown class: " + name);
                        }
                    }
                }}
        );

        this.wield = data.get("wield");

        // Set damage value from file or use a random number if not provided
        if (data.containsKey("damage")) {
            this.damage = Integer.parseInt(data.get("damage"));
        } else {
            this.damage = Randomizer.INSTANCE.getRandomValue(DAMAGE_MIN_VALUE, AppConfig.WEAPON_ATTRIBUTE_VALUE_UPPER_BOUND);
        }

        // Give a random attribute bonus using damage as the base value
        this.attribute = new Attribute(StatsManager.INSTANCE.getRandomAttributeName(), damage);
    }

    /**
     * Returns how much damage this weapon deals.
     *
     * @return the damage value
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Returns how this weapon is used (either "one-handed" or "two-handed").
     *
     * @return the wield type of the weapon
     */
    public String getWield() {
        return wield;
    }

    /**
     * Returns the attribute stat that this weapon boosts.
     *
     * @return the attribute stat object
     */
    @Override
    public BaseStat getStat() {
        return attribute;
    }

    /**
     * Checks if the weapon is a two-handed weapon.
     *
     * @return {@code true} if it is two-handed, {@code false} otherwise
     */
    public boolean isTwoHanded() {
        return wield != null && wield.toLowerCase().contains("two handed");
    }

    /**
     * Returns a descriptive name for the weapon,
     * for example "Iron Sword of Strength".
     *
     * @return the name of the weapon with its attribute
     */
    @Override
    public String toString() {
        return String.format("%s of %s", getGearName(), attribute.getStatName());
    }
}
