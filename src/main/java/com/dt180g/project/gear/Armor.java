package com.dt180g.project.gear;

import com.dt180g.project.characters.heroes.Cleric;
import com.dt180g.project.characters.heroes.Ranger;
import com.dt180g.project.characters.heroes.Warrior;
import com.dt180g.project.characters.heroes.Wizard;
import com.dt180g.project.stats.BaseStat;
import com.dt180g.project.stats.Trait;
import com.dt180g.project.stats.StatsManager;
import com.dt180g.project.support.AppConfig;
import com.dt180g.project.support.Randomizer;

import java.util.ArrayList;
import java.util.Map;

/**
 * Armor is a type of gear that provides protection.
 * Each armor piece has a material and gives a bonus to a random trait.
 * Armor can only be used by some character classes.
 *
 * @author Marjan Motafeghizenoz
 */
public final class Armor extends BaseGear {
    private final int protection;
    private final String material;
    private final Trait trait;
    private static final int RANDOM_LOWER_BOUND = 1;

    /**
     * Constructs a new armor item using data from a map.
     * Initializes the armor's type, name, material, protection value,
     * allowed classes, and assigns a random trait bonus.
     *
     * @param data the armor data (type, name, material, class restrictions, etc.)
     * @throws IllegalArgumentException if a class restriction is unknown
     */
    public Armor(final Map<String, String> data) {
        super(
                data.get("type"),
                data.get("name"),
                new ArrayList<>() {{
                    for (String name : data.get("restriction").split(",")) {
                        switch (name.trim()) {
                            case AppConfig.HERO_WARRIOR -> add(Warrior.class);
                            case AppConfig.HERO_RANGER -> add(Ranger.class);
                            case AppConfig.HERO_WIZARD -> add(Wizard.class);
                            case AppConfig.HERO_CLERIC -> add(Cleric.class);
                            default -> throw new IllegalArgumentException("Unknown class: " + name);
                        }
                    }
                }}
        );

        // Set material
        this.material = data.get("material");

        // Set protection value (either from file or random)
        if (data.containsKey("protection")) {
            this.protection = Integer.parseInt(data.get("protection"));
        } else {
            this.protection = Randomizer.INSTANCE.getRandomValue(RANDOM_LOWER_BOUND, AppConfig.ARMOR_STAT_VALUE_UPPER_BOUND);
        }

        // Give a random trait bonus using protection value
        this.trait = new Trait(StatsManager.INSTANCE.getRandomTraitName(), protection);
    }

    /**
     * Returns how much protection this armor provides.
     *
     * @return the protection value as an integer
     */
    public int getProtection() {
        return protection;
    }

    /**
     * Returns the material of the armor (like "Iron" or "Cloth").
     *
     * @return the material of the armor
     */
    public String getMaterial() {
        return material;
    }

    /**
     * Returns the trait stat object that this armor grants.
     *
     * @return the trait stat object
     */
    @Override
    public BaseStat getStat() {
        return trait;
    }

    /**
     * Returns a descriptive name for the armor,
     * for example "Iron Helmet of Vitality".
     *
     * @return the name of the armor with the trait bonus
     */
    @Override
    public String toString() {
        return String.format("%s of %s", getGearName(), trait.getStatName());
    }
}
