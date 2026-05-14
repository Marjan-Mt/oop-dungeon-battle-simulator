package com.dt180g.project.characters.heroes;

import com.dt180g.project.characters.BaseCharacter;
import com.dt180g.project.characters.CharacterStats;
import com.dt180g.project.gear.Armor;
import com.dt180g.project.gear.GearManager;
import com.dt180g.project.gear.Weapon;
import com.dt180g.project.stats.BaseStat;
import com.dt180g.project.support.ActivityLogger;

import java.util.List;

import static com.dt180g.project.support.AppConfig.*;

/**
 * Abstract class for all hero types.
 * Handles hero name, gear setup, and stat adjustments.
 * Provides basic hero behavior such as equipping gear and managing stats.
 * Subclasses must implement hero-specific behavior.
 *
 * @author Marjan Motafeghizenoz
 */
public abstract class BaseHero extends BaseCharacter {
    /** Hero's full name. */
    private final String characterName;

    /**
     * Constructs a new hero with the given name and base attribute values.
     * Initializes stats, equips random gear, and applies gear stat bonuses.
     *
     * @param name the name of the hero
     * @param attributeValues list of attribute base values
     */
    public BaseHero(final String name, final List<Integer> attributeValues) {
        super(new CharacterStats(attributeValues));
        this.characterName = name;

        // Equip weapons and armor
        equipHero(this.getClass());

        // Apply weapon stat bonuses
        for (Weapon w : getEquipment().getWeapons()) {
            BaseStat stat = w.getStat();
            getCharacterStats().adjustStatStaticModifier(stat.getStatName(), stat.getModifiedValue());
        }

        // Apply armor stat bonuses
        for (Armor a : getEquipment().getArmorPieces()) {
            BaseStat stat = a.getStat();
            getCharacterStats().adjustStatStaticModifier(stat.getStatName(), stat.getModifiedValue());
        }
    }

    /**
     * Equips random gear for the hero based on their class.
     * Includes one-handed or two-handed weapons and armor for all slots.
     *
     * @param heroClass the class of the hero (e.g., Warrior, Ranger)
     */
    public void equipHero(final Class<?> heroClass) {
        var gear = getEquipment();
        var gearManager = GearManager.INSTANCE;

        // Equip one-handed weapons if possible
        while (gear.amountOfEmptyWeaponSlots() > 0) {
            Weapon weapon = gearManager.getRandomOneHandedWeapon(heroClass);
            if (weapon != null) {
                gear.addWeapon(weapon);
            } else {
                break;
            }
        }

        // Try adding two-handed weapon if both slots are empty
        if (gear.amountOfEmptyWeaponSlots() == 2) {
            Weapon weapon = gearManager.getRandomWeapon(heroClass);
            if (weapon != null && weapon.isTwoHanded()) {
                gear.addWeapon(weapon);
            }
        }

        // Equip armor for all slots
        List<String> armorSlots = List.of(ARMOR_HEAD, ARMOR_CHEST, ARMOR_LEGS, ARMOR_HANDS, ARMOR_FEET);
        for (String slot : armorSlots) {
            Armor armor = gearManager.getRandomArmorOfType(slot, heroClass);
            if (armor != null) {
                gear.addArmorPiece(slot, armor);
            }
        }
    }

    /**
     * Resets the hero's action points, hit points, and energy level to base values.
     * Typically used at the start of a new round.
     */
    public void resetHeroStats() {
        var stats = getCharacterStats();
        stats.resetActionPoints();
        stats.resetHitPoints();
        stats.resetEnergyLevel();
    }

    /**
     * Returns the hero's name.
     *
     * @return the hero's name as a String
     */
    @Override
    public String getCharacterName() {
        return characterName;
    }

    /**
     * Runs actions for this hero's turn.
     * Logs the hero's turn info and executes actions.
     */
    @Override
    public void doTurn() {
        if (isDead()) return;
        ActivityLogger.INSTANCE.logTurnInfo(getTurnInformation(""));
        executeActions(true);
    }

    /**
     * Heals the hero by the specified amount and returns the updated hit points.
     *
     * @param amount the amount of healing to apply
     * @return the updated hit points
     */
    @Override
    public int registerHealing(final int amount) {
        getCharacterStats().adjustHitPoints(amount);
        return getHitPoints();
    }

    /**
     * Applies incoming damage to the hero and returns a list containing
     * the amount absorbed by defense and the amount actually taken.
     *
     * @param amount the total damage to apply
     * @param isMagic {@code true} if the damage is magical, {@code false} if physical
     * @return a list [absorbed damage, taken damage]
     */
    @Override
    public List<Integer> registerDamage(final int amount, final boolean isMagic) {
        int defense = isMagic
                ? getCharacterStats().getMagicPower()
                : getCharacterStats().getDefenceRate();

        int absorbed = Math.min(defense, amount);
        int taken = amount - absorbed;
        getCharacterStats().adjustHitPoints(-taken);
        return List.of(absorbed, taken);
    }
}
