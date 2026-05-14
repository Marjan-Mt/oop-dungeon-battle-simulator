package com.dt180g.project.gear;

import com.dt180g.project.stats.BaseStat;
import java.util.List;

/**
 * Base class for all gear (like weapons and armor).
 * Stores gear type, name, and which classes can use it.
 * Subclasses must say which stat the gear gives.
 *
 * @author Marjan Motafeghizenoz
 */
public abstract class BaseGear {
    private final String type;                     // gear type (e.g., "sword", "helmet")
    private final String gearName;                 // the name of the item (e.g., "Iron Sword")
    private final List<Class<?>> classRestrictions; // which character classes can use this item

    /**
     * Makes a new gear item.
     *
     * @param type the gear type
     * @param name the gear name
     * @param classRestrictions list of allowed character classes
     */
    public BaseGear(final String type, final String name, final List<Class<?>> classRestrictions) {
        this.type = type;
        this.gearName = name;
        this.classRestrictions = classRestrictions;
    }

    /**
     * Returns the type of gear.
     *
     * @return the type of gear as a String
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the name of the gear.
     *
     * @return the name of the gear
     */
    public String getGearName() {
        return gearName;
    }

    /**
     * Returns the list of allowed character classes.
     *
     * @return a list of allowed classes
     */
    public List<Class<?>> getClassRestrictions() {
        return classRestrictions;
    }

    /**
     * Checks if a character class is allowed to use this gear.
     *
     * @param clazz the character class
     * @return true if allowed, false if not
     */
    public boolean checkClassRestriction(final Class<?> clazz) {
        return getClassRestrictions().contains(clazz);
    }

    /**
     * Must be implemented by subclasses to return the stat this gear gives.
     *
     * @return a stat object (e.g., Strength +5)
     */
    public abstract BaseStat getStat();

    /**
     * Returns the name of the gear when printed.
     *
     * @return the name of the gear
     */
    @Override
    public String toString() {
        return gearName;
    }
}
