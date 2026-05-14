# Final Project

## Environments & Tools

This project was developed on a MacBook Air (M1, 2020) running macOS Sonoma 14.5. The system was equipped with
an Apple M1 chip and 8 GB of RAM.
The development environment for this assignment consisted of IntelliJ IDEA as the integrated development environment
(IDE), suitable for Java development. Java version 21.0.6 (LTS) was used as the programming language. Maven version
3.9.9 served as the build automation tool, and Git version 2.46.1 was used for version control. The project
repository was managed using Bitbucket, as introduced by the university.

## Purpose

The aim of this project is to implement a turn-based dungeon crawler game using Object-Oriented Programming principles.  
This project will simulate a fantasy-style turn-based game in which a group of heroes will travel through a dark dungeon.  
The dungeon will consist of multiple levels, and each level will become harder than the previous one. In each stage, the
heroes will face a group of undead enemies (skeletons). In the end, if they survive, they will fight the main boss of
the game, **Bertil the Lich Lord**.

The game will be fully simulated, meaning the player will not control the game directly. Instead, the system will run
the game and display everything step by step. The order of actions will be determined based on each character's
**Action Points (AP)** — the one with the highest AP will act first.

Each hero will have unique **abilities**, **equipment** (like weapons and armor), and **stats**. Similarly, enemies will
also have power and weapons, but they will not wear armor. Heroes will be able to **attack**, **cast spells**, or **heal
their teammates** during combat.

The gameplay system will rely on core object-oriented principles such as **inheritance**, **abstraction**, and the
**Singleton pattern**, and will connect multiple components including character logic, combat behavior, gear, and stat management into one cohesive simulation.


### Concrete Goals

- Create the **``StatsManager``** and **``GearManager``** classes as Singletons, so the game can use the same data for stats and gear everywhere.
- Build a stat system using classes like **``BaseStat``**, **``Attribute``**, **``Trait``**, and **``CombatStat``**. These should support changes during the game and give correct values for things like attack, defense, energy, and healing.
- Make a gear system with a base class **``BaseGear``**, and two types: **``Armor``** and **``Weapon``**. Gear should give random bonuses using the **``Randomizer``** tool, and should only be usable by the correct hero class.
- Add different abilities using the **``BaseAbility``** class. These include strong attacks, healing skills, magic spells, and group abilities. Each ability uses action points and energy, and has its own effect.
- Design the characters using a base class **``BaseCharacter``**, and then create specific heroes like **``Warrior``**, **``Cleric``**, **``Ranger``**, and **``Wizard``**, as well as enemies like **``SkeletonWarrior``**, **``SkeletonMage``**, and **``LichLord``**. Each character must have the correct stats, gear, and abilities from the beginning.
- Let the game run using the teacher’s provided code: **``GameEngine``** and **``GameRunner``**. These manage turn order, increase the challenge level as the game progresses, and show the final result (win or loss).
- Make sure everything works properly by passing all unit tests related to stats, gear, abilities, and character creation. This ensures the system behaves as expected.
- Follow the class diagram (**UML**), folder structure, and naming rules exactly as described in the project instructions. Use object-oriented programming ideas like **inheritance**, **abstraction**, and the **Singleton** pattern correctly and clearly.

## Procedures

The development process began by `adhering to the modular package structure defined in the project specification`. This
architecture encouraged a `clear separation of concerns`, dividing responsibilities between character stats, equipment 
logic, ability mechanics, and runtime behavior. `Structuring the system from the outset according to the UML diagram` 
reduced interdependencies and made later debugging and testing significantly easier.

Development started with the `stats subsystem`, which would serve as the foundation for all character-based logic. To 
avoid code duplication and ensure consistent behavior across various stat types, a decision was made to `introduce an 
abstract superclass, BaseStat`. This class encapsulated shared responsibilities such as storing base values, applying 
modifiers, and computing the final effective value. A `design challenge` arose in representing both persistent and 
temporary changes to stats. To address this, the stat logic was divided into `static modifiers` (for long-term changes 
from gear) and `dynamic modifiers` (for temporary effects during combat). The method `getModifiedValue()` was introduced
as a central calculation point.

Initially, all stat types—`Attribute`, `Trait`, and `CombatStat`—were planned to inherit from this base. However, it 
became evident that while `Attribute` and `Trait` could share identical logic, `CombatStat` required `dynamic 
calculations based on other stats`. Rather than override logic piecemeal, a clearer separation was achieved by 
`overriding getBaseValue()` in `CombatStat`, which computes its value as a function of one `Attribute` and one `Trait`, 
scaled by a constant defined in `AppConfig`.

To support diversity and randomization during character creation, a `centralised stat name generator` was needed. The 
`StatsManager` class was introduced as a `Singleton using eager initialization`. The latter approach was chosen to 
`reduce coupling` and allow stat name lists to be easily maintained and expanded.

Once the stat system was in place, development shifted to the `gear package`. The key design concern was how to `model 
both common and unique behavior across gear types`. To enforce consistency and reuse, an abstract `BaseGear` class was 
introduced, providing shared fields and logic. The abstract class was ultimately chosen to `encapsulate shared storage 
and logic`.

Subclassing this base, `Weapon` and `Armor` were implemented to represent offensive and defensive equipment. These 
classes consumed data from JSON files via a `Map<String, String>`. One recurring issue was handling `missing or 
malformed data`. `Fallback logic` was implemented: if required fields were absent, random values were generated using 
the `Randomizer` utility. `Weapons` were linked to `Attribute` stats, while `Armor` generated `Trait` stats, with both 
overriding `getStat()`.

The decision to implement `GearManager` as a `Singleton` arose from the need for global access and shared state. Filtering
logic such as `getRandomOneHandedWeapon()` required `careful handling of class constraints and compatibility logic`.

Attention then shifted to the `abilities subsystem`. The abstract class `BaseAbility` was introduced to define a 
standard interface and behavior for all in-game abilities. Common logic was placed in the base class, while specific 
logic was delegated to subclasses. A helper method, `performAbility()`, was developed to integrate with the `GameEngine`.

Physical abilities like `Whirlwind` and `FocusedShot` used constants from `AppConfig`. Magical ones like 
`ElementalBlast` and `GroupHeal` added complexity. A recurring issue was output formatting; `overriding toString()`
helped produce customized names.

Character construction began with the `BaseCharacter` class. It bundled together stats, equipment, and abilities. 
Managing action flow used `determineActions()` and `executeActions()` to ensure fairness and prevent rule-breaking.

To manage gear rules, `CharacterEquipment` was created. It used a `List` for weapons and a `Map` for armor. Edge cases 
like dual-wielding were handled through validation methods such as `amountOfEmptyWeaponSlots()` and `addArmorPiece()`.

For stat access and updates, `CharacterStats` consolidated functionality. `Attributes` were initialized using a 
`multiplier from AppConfig`, while `CombatStat` responded dynamically to stat changes.

The `BaseHero` class extended `BaseCharacter`. Subclasses (e.g., `Ranger`, `Cleric`) passed config data to the base 
class, which called `equipHero()`. This ensured `static modifiers` from gear were correctly applied.

The `enemy hierarchy mirrored the hero structure`. `BaseEnemy` handled enemy-specific behavior. The method 
`equipEnemy()` used `two-pass logic` to ensure enemies had at least one weapon. Subclasses like `SkeletonMage` and
`LichLord` had unique abilities and strengths.

The final system component was the `ActivityLogger`, located in the `support package`. This `Singleton` replaced 
`System.out.println` with Java’s `Logger API`. A `custom formatter` with `ANSI color codes` improved clarity. 
The solution involved splitting logs and highlighting `HP changes` or `death indicators`.

The final design allowed `developers to test visually` and `players to understand combat outcomes intuitively`.

## Discussion
### Purpose Fulfillment

The goal of creating the `StatsManager` and `GearManager` classes as Singletons in this project was fully achieved. 
Following the instructions in the PDF and the UML diagram, this goal ensures that there is only one copy of each of 
these classes in the whole program, and that all game parts (like characters, combat system, and equipment) use the 
same data without conflicts. This was done by using eager initialization and defining constants like `INSTANCE = new 
StatsManager()` and `INSTANCE = new GearManager()`. This approach makes sure that as soon as the class is loaded, 
one ready instance is available, and no extra instances can be created.
Also, the constructor of each class was made private, which is an important part of the Singleton pattern. This prevents
other parts of the code from making new objects of these classes. This design not only ensures that data about stats 
(like attribute names and values in `StatsManager`) and gear (like full lists of armor and weapons in `GearManager`) is
managed in one place, but also follows key object-oriented principles like Single Responsibility and Single Point of 
Truth.
This precise implementation of Singleton in `GearManager` and `StatsManager` made it easy for other modules (like 
characters and combat system) to always get the same data without any conflicts. For example, heroes and enemies got 
their gear from the shared `GearManager.INSTANCE` list, and whenever random names or stat values were needed, they came
from the `StatsManager` Singleton. This design made sure the whole game worked together smoothly and without errors, and
also kept the code clean, reliable, and ready for future updates.

The second goal of the project was to create a `stat system` using the classes `BaseStat`, `Attribute`, `Trait`, and 
`CombatStat`. This system had to support changes during the game and give the correct values for things like attack, 
defense, energy, and healing.
To reach this goal, I first made the `BaseStat` class. It manages the base value and modifiers (both static and dynamic).
Methods like `adjustDynamicModifier()` and `adjustStaticModifier()` were added to change these modifiers during the g
ame, and a reset method was also added to return values to their base at the start of each round.
Next, the `Attribute` and `Trait` classes were directly built from `BaseStat`. The main stats (Attributes) like Strength
and Dexterity were multiplied by a constant from the config, and the extra stats (Traits) like Vitality and Energy had 
fixed values. The `CombatStat` class was also designed to always calculate its value by combining an Attribute and a 
Trait. This made sure it was always correct and updated if the Attributes or Traits changed.
In the `CharacterStats` class, all these stats were stored in a Map so they could be easily and quickly accessed by 
name. Methods like `getTotalActionPoints()` and `getPhysicalPower()` were also added so that these values could be used
quickly and without problems during the game.
This `stat system` was built exactly as shown in the UML and used object-oriented ideas like inheritance and 
encapsulation. The ability to change dynamically helped keep the game system alive and active. This system was tested 
in other parts (like abilities and combat) and always returned the correct values and worked perfectly.

The third goal was about making the `gear system` with three main classes: `BaseGear`, `Armor`, and `Weapon`. To reach 
this goal, the `BaseGear` class was made as a parent for all gear. In this class, common things like the name, the type,
and the static changes of the gear were stored. This helped stop repeating the same code and made a strong base for the 
gear.
Then, two classes were made: `Armor` and `Weapon`. Both used `BaseGear` as a parent. The `Weapon` class kept track of 
things like the weapon type (like one-handed or two-handed) and how much damage it could do. The `Armor` class was made 
for different armor pieces and kept the protection value.
A big part of this goal was using the `Randomizer` tool. This tool was used to add random values to the gear, so every
time a weapon or armor was made, the power or protection would be different and interesting. This made the game more 
exciting and let every hero or enemy have special gear.
To make sure that only the right hero could use certain gear, checks were added when putting on gear. For example, an 
enemy could not wear armor made only for a hero. This was done by using the `addWeapon()` and `addArmorPiece()` methods. 
These methods checked the rules about empty slots and if the gear type was allowed.

The fourth goal was about making the ability system. This system had a main class called `BaseAbility` and different 
types of abilities, like strong attacks, healing skills, magic spells, and group abilities. To reach this goal, the 
`BaseAbility` class was made so that all abilities would be built from it. This made it easy to have things like action
point cost (AP) and energy cost in one place, and all abilities used this base setup.
Then, for every type of ability, a separate class was made. For example, `WeaponAttack` was for a simple attack, 
`HeavyAttack` was for a strong attack, `FocusedHeal` was for healing one target, and magic abilities like 
`ElementalBolt` and `ElementalBlast` were for fire, ice, and air attacks.
Each ability had an `execute()` method that calculated how strong the attack or healing was and targeted the right 
enemies or allies. The `isMagic()` and `isHeal()` methods told if the ability was magic or healing. This way, every 
ability worked in its own way.
In the end, all these abilities were given to heroes and enemies so they could use them during fights.

The fifth goal was about making the characters by using a main class called `BaseCharacter` and then building special 
classes for the heroes and enemies. The `BaseCharacter` class was used to keep all the common things like stats, gear, 
and abilities in one place. This made it easier and stopped repeating the same code.
After that, the classes for the heroes were made: `Warrior`, `Cleric`, `Ranger`, and `Wizard`. Each hero got the right 
gear, abilities, and starting stats. For the enemies, classes like `SkeletonWarrior`, `SkeletonMage`, and `LichLord` 
were made. Each enemy had the same setup: a name, the right stats, gear, and special abilities.
This design made sure that every character, hero or enemy, was ready to join the game with everything they needed — 
from the right gear to the right abilities.

The sixth goal was about using the ready-made `GameRunner` and `GameEngine` classes that the teacher gave us. These 
classes already had the full structure to run the game, manage the turns, and show the final result. So there was no 
need to change them. Instead, after finishing the characters and other parts (like stats, gear, and abilities), we used 
these ready classes to run the game. They took care of everything, like starting the game, going through the turns, 
and telling who won. This made it easy to finish this goal, because the teacher’s code was enough and worked well.

The seventh goal was to make sure all code and systems work correctly and pass all unit tests. This was important to 
make sure everything like stats, gear, abilities, and character creation worked the right way. Each part of the code 
used in the game had one or more tests to check if it worked properly. When all tests passed, we knew the system was
complete and ready to use.

The eighth goal was to follow the class diagram (UML), folder structure, and naming rules exactly as the project 
instructions said. This helped us keep everything clean and organized. It also made it easier to understand how different
parts of the code worked together. By using object-oriented ideas like inheritance and abstraction, we made sure the 
design was clear and easy to build on in the future.

### Alternative Approaches

Another way to make the Singleton could be using the lazy initialization method. In that way, the Singleton is not 
created right away. It is only created when someone first asks for it. For example:

```java
public static StatsManager getInstance() {
    if (instance == null) {
        instance = new StatsManager();
    }
    return instance;
}
```
But the project instructions and UML diagram said to use the eager way. The eager way makes sure the Singleton is always
there and ready. This is important because the managers are needed from the start for things like getting weapons and 
stats. Also, the eager way avoids problems if two people try to make the Singleton at the same time.
Another idea could be to use dependency injection (DI). In that idea, the managers would be made outside and passed to 
the parts of the game that need them. DI is good for testing but not needed here because everyone shares the same 
managers. Using Singleton directly was easier and followed the instructions, so I used it to keep the code simple.

Instead of keeping `CombatStat` as its own thing in the `CharacterStats` class, another way was possible. In that way, 
`CombatStat` wouldn’t be stored at all. Whenever the game needed the `CombatStat` number (like for attacks or healing), 
it would just calculate it on the spot by adding the attribute and trait numbers together.
This would always make sure the `CombatStat` was right, even if the attribute or trait changed. But it would also mean 
the game would have to do the math every time, which could slow things down a bit if it happened too much.
In this project, keeping `CombatStat` as its own thing made the code easier and faster. But in bigger games with more 
changes, calculating it each time might be a better idea.


## Personal Reflections

This project was a valuable learning experience for me. At first, working with many classes and following the UML 
structure felt overwhelming, but as I progressed, I started to understand how everything connected. I became more 
comfortable with object-oriented design, especially using inheritance and abstract classes to reduce repetition.

Understanding how to use the Singleton pattern correctly and applying it in a practical way helped me a lot. Also, 
writing code that passes tests taught me to think more carefully about edge cases and to make my methods more reliable.

One of the biggest lessons I learned was how even small changes in one class can affect many others. This made me more 
careful and systematic when refactoring or adding new features.

Overall, I feel more confident about working with larger codebases, and I now see the importance of planning, 
consistency, and clean design.
