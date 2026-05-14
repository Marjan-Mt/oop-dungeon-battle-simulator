package com.dt180g.project.characters;

import com.dt180g.project.gear.Armor;
import com.dt180g.project.gear.Weapon;
import com.dt180g.project.support.AppConfig;

import java.util.*;

/**
 * Container for character weapons and armor pieces.
 * Handles equipping logic and provides total protection/damage values.
 * Manages weapon and armor slots and their modifiers.
 * @author Marjan Motafeghizenoz
 */
public final class CharacterEquipment {
    private final List<Weapon> weapons;
    private final Map<String, Armor> armorPieces;

    /**
     * Initializes empty equipment lists for weapons and armor.
     */
    public CharacterEquipment() {
        this.weapons = new ArrayList<>(2);
        this.armorPieces = new HashMap<>();
    }

    /**
     * Returns the list of equipped weapons.
     *
     * @return list of weapons
     */
    public List<Weapon> getWeapons() {
        return weapons;
    }

    /**
     * Returns the list of equipped armor pieces.
     *
     * @return list of armor pieces
     */
    public List<Armor> getArmorPieces() {
        return new ArrayList<>(armorPieces.values());
    }

    /**
     * Calculates total damage from all equipped weapons.
     *
     * @return total weapon damage
     */
    public int getTotalWeaponDamage() {
        return weapons.stream().mapToInt(Weapon::getDamage).sum();
    }

    /**
     * Calculates total protection from all equipped armor pieces.
     *
     * @return total armor protection
     */
    public int getTotalArmorProtection() {
        return armorPieces.values().stream().mapToInt(Armor::getProtection).sum();
    }

    /**
     * Returns the number of empty weapon slots.
     * Takes into account two-handed weapons occupying both slots.
     *
     * @return number of empty weapon slots (0, 1, or 2)
     */
    public int amountOfEmptyWeaponSlots() {
        if (weapons.size() == 1 && weapons.get(0).isTwoHanded()) {
            return 0;
        }
        return 2 - weapons.size();
    }

    /**
     * Returns the number of empty armor slots.
     * Armor slots are head, chest, legs, hands, and feet.
     *
     * @return number of empty armor slots
     */
    public int amountOfEmptyArmorSlots() {
        List<String> allArmorSlots = List.of(
                AppConfig.ARMOR_HEAD,
                AppConfig.ARMOR_CHEST,
                AppConfig.ARMOR_LEGS,
                AppConfig.ARMOR_HANDS,
                AppConfig.ARMOR_FEET
        );
        return (int) allArmorSlots.stream().filter(slot -> !armorPieces.containsKey(slot)).count();
    }

    /**
     * Attempts to add a weapon to the equipment.
     * Two-handed weapons require both slots to be free.
     * One-handed weapons cannot be added if a two-handed weapon is equipped.
     *
     * @param weapon the weapon to add
     * @return true if the weapon was added successfully, false otherwise
     */
    public boolean addWeapon(final Weapon weapon) {
        if (weapon.isTwoHanded()) {
            if (!weapons.isEmpty()) return false;
        } else {
            if (weapons.stream().anyMatch(Weapon::isTwoHanded)) return false;
            if (weapons.size() >= 2) return false;
        }

        weapons.add(weapon);
        return true;
    }

    /**
     * Attempts to add an armor piece in a specified slot.
     * Only valid slots accepted, and slot must be empty.
     *
     * @param slot armor slot name (head, chest, legs, hands, feet)
     * @param armor armor piece to add
     * @return true if armor piece was added successfully, false otherwise
     */
    public boolean addArmorPiece(final String slot, final Armor armor) {
        List<String> validSlots = List.of(
                AppConfig.ARMOR_HEAD,
                AppConfig.ARMOR_CHEST,
                AppConfig.ARMOR_LEGS,
                AppConfig.ARMOR_HANDS,
                AppConfig.ARMOR_FEET
        );

        if (validSlots.contains(slot) && !armorPieces.containsKey(slot)) {
            armorPieces.put(slot, armor);
            return true;
        }

        return false;
    }

    /**
     * Returns a formatted string describing all equipped weapons and armor pieces,
     * including their type, damage/protection, and stat bonuses.
     *
     * @return formatted equipment description
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AppConfig.ANSI_BLUE).append("EQUIPMENT").append(AppConfig.ANSI_RESET).append("\n");

        for (Weapon weapon : weapons) {
            sb.append(String.format(
                    "%s%-12s%s|  %s%-22s%s|  %s%-12s%s%s+%2d%s  |  %s%-30s%s  %s+%2d%s\n",
                    AppConfig.ANSI_WHITE, "[" + weapon.getType().toUpperCase() + "]", AppConfig.ANSI_RESET,
                    AppConfig.ANSI_PURPLE, weapon.getWield(), AppConfig.ANSI_RESET,
                    AppConfig.ANSI_RED, "Damage", AppConfig.ANSI_RESET,
                    AppConfig.ANSI_YELLOW, weapon.getDamage(), AppConfig.ANSI_RESET,
                    AppConfig.ANSI_CYAN, weapon.getGearName() + " of " + weapon.getStat().getStatName(), AppConfig.ANSI_RESET,
                    AppConfig.ANSI_YELLOW, weapon.getStat().getModifiedValue(), AppConfig.ANSI_RESET
            ));
        }

        for (Map.Entry<String, Armor> entry : armorPieces.entrySet()) {
            Armor armor = entry.getValue();
            sb.append(String.format(
                    "%s%-12s%s|  %s%-22s%s|  %s%-12s%s%s+%2d%s  |  %s%-30s%s  %s+%2d%s\n",
                    AppConfig.ANSI_WHITE, "[" + entry.getKey().toUpperCase() + "]", AppConfig.ANSI_RESET,
                    AppConfig.ANSI_PURPLE, armor.getMaterial(), AppConfig.ANSI_RESET,
                    AppConfig.ANSI_RED, "Protection", AppConfig.ANSI_RESET,
                    AppConfig.ANSI_YELLOW, armor.getProtection(), AppConfig.ANSI_RESET,
                    AppConfig.ANSI_CYAN, armor.getGearName() + " of " + armor.getStat().getStatName(), AppConfig.ANSI_RESET,
                    AppConfig.ANSI_YELLOW, armor.getStat().getModifiedValue(), AppConfig.ANSI_RESET
            ));
        }

        return sb.toString();
    }
}
