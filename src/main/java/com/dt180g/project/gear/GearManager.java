package com.dt180g.project.gear;

import com.dt180g.project.support.IOHelper;
import com.dt180g.project.support.Randomizer;

import java.util.*;
import java.util.stream.Collectors;

/**
 * This class stores and manages all gear items (weapons and armor).
 * It is a singleton, so only one copy of this class exists.
 * It loads weapons and armor from JSON files.
 * You can get gear by type, by class restriction, or randomly.
 *
 * @author Marjan Motafeghizenoz
 */
public final class GearManager {
    /** The only instance of this class (singleton). */
    public static final GearManager INSTANCE = new GearManager();

    private final Map<String, List<Weapon>> weapons;     // All weapons grouped by type
    private final Map<String, List<Armor>> armorPieces;  // All armor pieces grouped by type

    /**
     * Private constructor that runs once to load all gear from JSON files.
     * Initializes the weapon and armor lists, and sorts two-handed weapons to the top.
     */
    private GearManager() {
        weapons = new HashMap<>();
        armorPieces = new HashMap<>();

        // Load weapons from file
        List<Map<String, String>> weaponData = IOHelper.readFromFile("gear_weapons.json");
        for (Map<String, String> item : weaponData) {
            Weapon weapon = new Weapon(item);
            List<Weapon> list = weapons.computeIfAbsent(weapon.getType(), k -> new ArrayList<>());
            list.add(weapon);
        }

        // Move two-handed weapons to the top of each weapon list
        for (List<Weapon> list : weapons.values()) {
            List<Weapon> twoHanded = new ArrayList<>();
            List<Weapon> oneHanded = new ArrayList<>();
            for (Weapon w : new ArrayList<>(list)) {
                if (w.isTwoHanded()) twoHanded.add(w);
                else oneHanded.add(w);
            }
            list.clear();
            list.addAll(twoHanded);
            list.addAll(oneHanded);
        }

        // Load armor from file
        List<Map<String, String>> armorData = IOHelper.readFromFile("gear_armor.json");
        for (Map<String, String> item : armorData) {
            Armor armor = new Armor(item);
            armorPieces.computeIfAbsent(armor.getType(), k -> new ArrayList<>()).add(armor);
        }
    }

    /**
     * Gets all weapons grouped by their type.
     *
     * @return a map with weapon type as key and list of weapons as value
     */
    public Map<String, List<Weapon>> getAllMappedWeapons() {
        return weapons;
    }

    /**
     * Gets all armor pieces grouped by their type.
     *
     * @return a map with armor type as key and list of armor pieces as value
     */
    public Map<String, List<Armor>> getAllMappedArmorPieces() {
        return armorPieces;
    }

    /**
     * Gets all weapons of a specific type (e.g., "sword").
     *
     * @param type the weapon type
     * @return list of weapons of that type, or empty list if none found
     */
    public List<Weapon> getWeaponsOfType(String type) {
        return weapons.getOrDefault(type, Collections.emptyList());
    }

    /**
     * Gets a random weapon that the given character class can use.
     *
     * @param characterClass the class of the character
     * @return a random allowed weapon, or null if none available
     */
    public Weapon getRandomWeapon(Class<?> characterClass) {
        List<Weapon> allowedWeapons = weapons.values().stream()
                .flatMap(List::stream)
                .filter(w -> w.checkClassRestriction(characterClass))
                .toList();

        return allowedWeapons.isEmpty() ? null :
                allowedWeapons.get(Randomizer.INSTANCE.getRandomValue(allowedWeapons.size() - 1));
    }

    /**
     * Gets a random weapon from specific types.
     *
     * @param types list of weapon types (e.g., ["axe", "sword"])
     * @return a random weapon from the selected types, or null if none available
     */
    public Weapon getRandomWeapon(List<String> types) {
        List<Weapon> selected = types.stream()
                .flatMap(type -> getWeaponsOfType(type).stream())
                .toList();

        return selected.isEmpty() ? null :
                selected.get(Randomizer.INSTANCE.getRandomValue(selected.size() - 1));
    }

    /**
     * Gets a random one-handed weapon that a class is allowed to use.
     *
     * @param characterClass the character's class
     * @return a random one-handed weapon, or null if none available
     */
    public Weapon getRandomOneHandedWeapon(Class<?> characterClass) {
        List<Weapon> allowedWeapons = weapons.values().stream()
                .flatMap(List::stream)
                .filter(w -> w.checkClassRestriction(characterClass) && !w.isTwoHanded())
                .toList();

        return allowedWeapons.isEmpty() ? null :
                allowedWeapons.get(Randomizer.INSTANCE.getRandomValue(allowedWeapons.size() - 1));
    }

    /**
     * Gets a random one-handed weapon from specific types.
     *
     * @param types list of weapon types
     * @return a random one-handed weapon from the given types, or null if none available
     */
    public Weapon getRandomOneHandedWeapon(List<String> types) {
        List<Weapon> selected = types.stream()
                .flatMap(type -> getWeaponsOfType(type).stream())
                .filter(w -> !w.isTwoHanded())
                .toList();

        return selected.isEmpty() ? null :
                selected.get(Randomizer.INSTANCE.getRandomValue(selected.size() - 1));
    }

    /**
     * Gets all armor pieces that a class is allowed to wear.
     *
     * @param characterClass the character's class
     * @return list of allowed armor pieces
     */
    public List<Armor> getAllArmorForRestriction(Class<?> characterClass) {
        return armorPieces.values().stream()
                .flatMap(List::stream)
                .filter(a -> a.checkClassRestriction(characterClass))
                .collect(Collectors.toList());
    }

    /**
     * Gets one random armor piece of a given type that fits the class.
     *
     * @param type the armor type (e.g., "helmet")
     * @param characterClass the character's class
     * @return a random armor piece, or null if none available
     */
    public Armor getRandomArmorOfType(String type, Class<?> characterClass) {
        return armorPieces.getOrDefault(type, Collections.emptyList()).stream()
                .filter(a -> a.checkClassRestriction(characterClass))
                .findAny()
                .orElse(null);
    }
}
