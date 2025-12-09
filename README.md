# CS611-Assignment 4
## Monsters and Heroes
---------------------------------------------------------------------------

- Name: Liang Yu Lin
- Email: lin0326@bu.edu
- Student ID: U55834159


## Files 
---------------------------------------------------------------------------
assignment_4/  
├── src/                                           (All Java source files)
│
│   ├── battle/                                    (Complete battle system)
│   │   ├── actions/                               (Actions heroes can perform in combat)
│   │   │   ├── Action.java                        (Interface for all combat actions)
│   │   │   ├── AttackAction.java                  (Handles basic attack + weapon durability)
│   │   │   ├── CastSpellAction.java               (Spell casting, damage, debuffs)
│   │   │   ├── EscapeAction.java                  (Escape chance calculation)
│   │   │   └── UsePotionAction.java               (Potion usage and stat boosts)
│   │   │
│   │   ├── generators/
│   │   │   └── RewardManager.java                 (Gold/EXP distribution after battle)
│   │   │
│   │   ├── Battle.java                            (Handles full battle loop with rounds)
│   │   └── BattleManager.java                     (Controls hero/monster turns and outcome)
│
│   ├── characters/                                (All hero and monster classes)
│   │   ├── heros/
│   │   │   ├── heroclass/
│   │   │   │   ├── Paladin.java                   (Paladin class: high dexterity & defense scaling)
│   │   │   │   ├── Sorcerer.java                  (Sorcerer class: high mana & agility scaling)
│   │   │   │   └── Warrior.java                   (Warrior class: high strength scaling)
│   │   │   │
│   │   │   ├── Hero.java                          (Base hero class: stats, level-up, spells, items)
│   │   │   ├── HeroEquipment.java                 (Handles equipping weapons/armor + durability)
│   │   │   ├── HeroFactory.java                   (Loads heroes from data files)
│   │   │   ├── HeroInventory.java                 (Backpack, spell list, potion list)
│   │   │   └── Party.java                         (Represents a party of heroes)
│   │   │
│   │   └── monsters/
│   │       ├── Monster.java                       (Monster stats + debuffs + combat behavior)
│   │       └── MonsterFactory.java                (Generates monsters scaled to hero level)
│
│   ├── equipment/
│   │   └── EquipmentMenu.java                     (UI for equipping/unequipping gear)
│
│   ├── game/
│   │   ├── GameEngine.java                        (Main game loop: movement, battles, markets)
│   │   ├── GameInitializer.java                   (Initial setup utilities)
│   │   ├── GameOver.java                          (Game over screen + restart logic)
│   │   ├── Main.java                              (Program entry point)
│   │   └── WelcomeScreen.java                     (Colored ASCII intro + tutorial text)
│
│   ├── inventory/
│   │   └── inventory.java                         (inventory management for heroes and monsters)
│
│   ├── items/                                     (All item systems)
│   │   ├── armor/
│   │   │   └── Armor.java                         (Armor with durability + defense reduction)
│   │   ├── potion/
│   │   │   └── Potion.java                        (Stat-boosting and recovery potions)
│   │   ├── spell/
│   │   │   ├── Spell.java                         (Spell class: damage, mana cost, debuffs)
│   │   │   └── SpellFactory.java                  (Loads spell files)
│   │   ├── weapon/
│   │   │   └── Weapon.java                        (Weapon class with hands + durability)
│   │   ├── Item.java                              (Base class for all item types)
│   │   └── ItemFactory.java                       (Loads all weapons/armor/potions/spells)
│
│   ├── market/
│   │   └── Market.java                            (Buying/selling items, switching heroes)
│
│   ├── utils/
│   │   ├── FileLoader.java                        (Reusable file-loading helper)
│   │   ├── InputHelper.java                       (Input validation and safe reading)
│   │   └── OutputHelper.java                      (Color output, slow typing effects)
│
│   └── world/
│       ├── CommonTile.java                        (Normal tile — may trigger battles)
│       ├── InaccessibleTile.java                  (Tile that cannot be entered)
│       ├── MarketTile.java                        (Triggers the market system)
│       ├── Tile.java                              (Base tile class)
│       └── WorldMap.java                          (Handles movement, map printing, battle triggers)
│
├── data/                                          (Game data files)
│   ├── Warriors.txt                               (Warrior stats)
│   ├── Paladins.txt                               (Paladin stats)
│   ├── Sorcerers.txt                              (Sorcerer stats)
│   ├── Weaponry.txt                               (Weapon list)
│   ├── Armory.txt                                 (Armor list)
│   ├── Potions.txt                                (Potion list)
│   ├── FireSpells.txt                             (Fire spell data)
│   ├── IceSpells.txt                              (Ice spell data)
│   ├── LightningSpells.txt                        (Lightning spell data)
│   ├── Dragons.txt                                (Monster data)
│   ├── Exoskeletons.txt                           (Monster data)
│   └── Spirits.txt                                (Monster data)
│
├── UML Diagram for Assignment 4.pdf               (UML diagram)
│
└── README.md                                      (Project documentation)
                      


## Notes
---------------------------------------------------------------------------
Please explain the cool features of your program. Anything that you feel like you did a good job at or were creative about, explain it in bullets here. Additionally, any design decisions should be made here.

Overall:
1. Implemented a colored, ANSI-based UI using OutputHelper, with yellow/orange/red tones to create a strong RPG console atmosphere.
2. Added typewriter / slowColorPrint effects for important narrative lines (battles, market, map events) to enhance immersion.
3. Designed a tile-based WorldMap with ASCII-art frame and a colored "MAP" banner, making the overworld feel like a classic RPG map.
4. Map tiles are randomly generated into common, market, and inaccessible tiles, making each run slightly different.
5. Implemented a modular battle system: hero phase and monster phase are separated and actions (attack, spell, potion, escape) are encapsulated into individual classes.
6. Heroes gain XP and levels, with different growth rates for strength/dexterity/agility; an ASCII EXP bar visually shows progression.
7. Weapons and armor support durability/uses, introducing long term resource management. Weapons can break, armor slowly degrades when absorbing damage.
8. Spells have limited uses and MP cost, each type applying different debuffs (Fire/Ice/Lightning), and are pooled in a spell book per hero.
9. Structurally separated code into packages (game, world, battle, characters, items, market, equipment, utils) to keep the project extendable and readable.
10. Input handling is centralized via InputHelper to avoid duplicated input parsing and to gracefully handle invalid input without crashing the game.


Battle System:
1. Battle flow clearly alternates between hero phase and monster phase, with a visible round counter and MP regeneration between rounds.
2. Hero actions are modeled via the Action interface (AttackAction, CastSpellAction, UsePotionAction, EscapeAction), making it easy to plug in new actions.
3. Spells apply different debuffs: Fire spells reduce defense. Ice spells reduce dodge chance.Lightning spells can stun monsters.
4. Monsters track debuff durations and automatically restore stats when effects expire, creating a rich turn-based status system.
5. Weapon attacks automatically consume durability; weapons break when uses reach zero and are unequipped with a message.
6. Armor is used to reduce incoming damage and also has durability, which depletes when damage is taken, adding tactical depth.
7. Escape chances are based on hero agility with a capped probability, so faster heroes are more likely to successfully flee.

World and Map:
1. Movement uses W/A/S/D controls, and invalid moves (e.g., walking into inaccessible tiles or outside the map) are detected and rejected with clear feedback.
2. The map system exposes a simple flag (heroEnteredMarket) so the GameEngine can react when the hero steps onto a market tile.

Market and Equipment:
1. The Market allows shopping per hero, showing who is currently shopping, their level, and gold.
2. Level and gold requirements are enforced, with clear error messages when the hero cannot buy an item.
3. Spells and potions are summarized with counts, making it easy to see available resources at a glance.

Heroes:
1. Party supports up to multiple heroes, checks if any hero is still alive, and prints a nicely formatted summary.
2. MonsterFactory loads multiple monster categories and selects monsters based on hero level (±1), ensuring battles are roughly level-appropriate.
3. Monsters display both base stats and debuff effects, so players can see when a monster’s defense or dodge has been reduced.

UI:
1. Colored outputs for different message categories:
Yellow/Orange for system prompts and menus
Red for warnings/errors
Green for gold and successful actions
2. Several messages use slowColorPrint or typewriter-like effects to emphasize key moments (battle start, market discovery, etc.).
3. Game over screen and welcome screen are styled with ASCII art, matching the RPG feel of the map and battle scenes.


## Source and Citations
Some ASCII art and inspiration for banners were adapted from public ASCII art collections such as:
https://www.asciiart.eu/
https://www.browserling.com/tools/text-to-ascii




## How to compile and run
---------------------------------------------------------------------------
Your directions on how to run the code. Make sure to be as thorough as possible! Ideally should resemble the lines below

1. Navigate to the directory "assignment_4" after unzipping the files
2. Run the following instructions:

Windows & Linux (PowerShell):
1. javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
2. java -cp out game.Main

Linux(Bash):
1. javac -encoding UTF-8 -d out $(find src -name "*.java")
2. java -cp out game.Main



## Input/Output Example
---------------------------------------------------------------------------

 _____ ______   ________  ________   ________  _________  _______   ________  ________
|\   _ \  _   \|\   __  \|\   ___  \|\   ____\|\___   ___\\  ___ \ |\   __  \|\   ____\
\ \  \\\__\ \  \ \  \|\  \ \  \\ \  \ \  \___|\|___ \  \_\ \   __/|\ \  \|\  \ \  \___|_
 \ \  \\|__| \  \ \  \\\  \ \  \\ \  \ \_____  \   \ \  \ \ \  \_|/_\ \   _  _\ \_____  \
  \ \  \    \ \  \ \  \\\  \ \  \\ \  \|____|\  \   \ \  \ \ \  \_|\ \ \  \\  \\|____|\  \
   \ \__\    \ \__\ \_______\ \__\\ \__\____\_\  \   \ \__\ \ \_______\ \__\\ _\ ____\_\  \
    \|__|     \|__|\|_______|\|__| \|__|\_________\   \|__|  \|_______|\|__|\|__|\_________\
                                       \|_________|                             \|_________|

 ________  ________   ________          ___  ___  _______   ________  ________  _______   ________      
|\   __  \|\   ___  \|\   ___ \        |\  \|\  \|\  ___ \ |\   __  \|\   __  \|\  ___ \ |\   ____\     
\ \  \|\  \ \  \\ \  \ \  \_|\ \       \ \  \\\  \ \   __/|\ \  \|\  \ \  \|\  \ \   __/|\ \  \___|_    
 \ \   __  \ \  \\ \  \ \  \ \\ \       \ \   __  \ \  \_|/_\ \   _  _\ \  \\\  \ \  \_|/_\ \_____  \   
  \ \  \ \  \ \  \\ \  \ \  \_\\ \       \ \  \ \  \ \  \_|\ \ \  \\  \\ \  \\\  \ \  \_|\ \|____|\  \  
   \ \__\ \__\ \__\\ \__\ \_______\       \ \__\ \__\ \_______\ \__\\ _\\ \_______\ \_______\____\_\  \ 
    \|__|\|__|\|__| \|__|\|_______|        \|__|\|__|\|_______|\|__|\|__|\|_______|\|_______|\_________\
                                                                                            \|_________|


====================================
         Welcome to Legends
         Monsters and Heroes
====================================

Welcome, adventurer!
In this world, brave heroes rise to challenge terrifying monsters.
Your goal is simple — fight, grow stronger, and survive.
Every victory grants experience and gold. Use them wisely to upgrade your skills and equipment!

========== How to Play ==========

Move around the world map using W / A / S / D
  W → Move Up
  A → Move Left
  S → Move Down
  D → Move Right

Explore:
  - Market Tiles (M) – Buy and sell weapons, armor, potions, and spells.
  - Common Tiles (.) – You may encounter monsters and enter battle.
  - Inaccessible Tiles (X) – These areas cannot be entered.

Battle System:
  - Your heroes act first each round.
  - Choose: Attack / Cast Spell / Use Potion / Equip
  - Then monsters strike back!
  - Win: Kill all monsters. Lose: All heroes fall.

Rewards:
  - Earn gold + experience.
  - Level up to grow stronger.

Hero Management:
  - Each hero has stats: Level, HP, MP, Str, Dex, Agi, Gold.
  - Equip 1 weapon + 1 armor.
  - Press I for party info or to use potions.

Map & Commands:
  - M → View world map
  - I → Show party info
  - Q → Quit game

Game Over:
  - If all heroes faint, the adventure ends.
  - Otherwise, journey continues — endless growth.

Tips:
  - Buy potions before dangerous fights!
  - Explore often — markets sell different items!
  - Heroes recover HP/MP slightly each battle round.

Press Enter to begin your journey...


Preparing your adventure...

How many heroes do you want (1–3)? 2

===============================
  Select Hero #1
===============================
Choose a hero class:
1. Warrior
2. Paladin
3. Sorcerer
> 2
Total heroes loaded: 6

Available PALADINs:
1. Parzival        | Lv: 1 | HP:1000 | MP: 300 | STR: 750 | AGI: 650 | DEX: 700 | Gold:2500

2. Sehanine_Moonbow | Lv: 1 | HP:1000 | MP: 300 | STR: 750 | AGI: 700 | DEX: 700 | Gold:2500

3. Skoraeus_Stonebones | Lv: 1 | HP:1000 | MP: 250 | STR: 650 | AGI: 600 | DEX: 350 | Gold:2500

4. Garl_Glittergold | Lv: 1 | HP:1000 | MP: 100 | STR: 600 | AGI: 500 | DEX: 400 | Gold:2500

5. Amaryllis_Astra | Lv: 1 | HP:1000 | MP: 500 | STR: 500 | AGI: 500 | DEX: 500 | Gold:2500

6. Caliber_Heist   | Lv: 1 | HP:1000 | MP: 400 | STR: 400 | AGI: 400 | DEX: 400 | Gold:2500

Select hero (0 = back): 5
Added hero: Amaryllis_Astra (paladin)

===============================
  Select Hero #2
===============================
Choose a hero class:
1. Warrior
2. Paladin
3. Sorcerer
> 3
Total heroes loaded: 6

Available SORCERERs:
1. Rillifane_Rallathil | Lv: 1 | HP:1000 | MP:1300 | STR: 750 | AGI: 450 | DEX: 500 | Gold:2500

2. Segojan_Earthcaller | Lv: 1 | HP:1000 | MP: 900 | STR: 800 | AGI: 500 | DEX: 650 | Gold:2500

3. Reign_Havoc     | Lv: 1 | HP:1000 | MP: 800 | STR: 800 | AGI: 800 | DEX: 800 | Gold:2500

4. Reverie_Ashels  | Lv: 1 | HP:1000 | MP: 900 | STR: 800 | AGI: 700 | DEX: 400 | Gold:2500

5. Kalabar         | Lv: 1 | HP:1000 | MP: 800 | STR: 850 | AGI: 400 | DEX: 600 | Gold:2500

6. Skye_Soar       | Lv: 1 | HP:1000 | MP:1000 | STR: 700 | AGI: 400 | DEX: 500 | Gold:2500

Select hero (0 = back): 6
Added hero: Skye_Soar (sorcerer)

 Party successfully created!

Your adventure begins!

 Current Party:
1. Amaryllis_Astra | Lv: 1 | HP:1000/1000 | MP: 500/ 500 | STR: 500 | AGI: 500 | DEX: 500 | Gold: 2500
EXP: [█                   ] 5/100
Weapon: None
Armor: None
Spells (0):
  - None

Potions (0):
  - None


2. Skye_Soar       | Lv: 1 | HP:1000/1000 | MP:1000/1000 | STR: 700 | AGI: 400 | DEX: 500 | Gold: 2500
EXP: [█                   ] 5/100
Weapon: None
Armor: None
Spells (0):
  - None

Potions (0):
  - None



Press ENTER to continue...


 _____ ______   ________  ________   
|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [H] [.] [X] [.] [.] [M] [X] [X]  ║
║  [.] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────

Enter command (W/A/S/D/I/E/Q): d
It's safe here... no monsters for now.
 _____ ______   ________  ________   
|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [.] [H] [X] [.] [.] [M] [X] [X]  ║
║  [.] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────

Enter command (W/A/S/D/I/E/Q): s
You've arrived at a Market!
You discovered a Market!

 Choose a hero to shop:
1. Amaryllis_Astra (Lv 1)
2. Skye_Soar (Lv 1)
Choose hero: 1

Welcome to the Market!

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 2500
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 1

Weapons for sale:
1. Sword           | DMG: 800 | Hands:1 | Uses:20 | Required Lv: 1 | 500 gold
2. Bow             | DMG: 500 | Hands:2 | Uses:30 | Required Lv: 1 | 300 gold
3. Scythe          | DMG:1100 | Hands:2 | Uses:30 | Required Lv: 6 | 1000 gold
4. Axe             | DMG: 850 | Hands:1 | Uses:20 | Required Lv: 5 | 550 gold
5. TSwords         | DMG:1600 | Hands:2 | Uses:30 | Required Lv: 8 | 1400 gold
6. Dagger          | DMG: 250 | Hands:1 | Uses:20 | Required Lv: 1 | 200 gold
Choose weapon number (0 cancel): 2
Amaryllis_Astra bought weapon: Bow

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 2200
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 3

Potions for sale:
1. Healing_Potion  | +100 Health          | ReqLv: 1 | 250 gold
2. Strength_Potion | + 75 Strength        | ReqLv: 1 | 200 gold
3. Magic_Potion    | +100 Mana            | ReqLv: 2 | 350 gold
4. Luck_Elixir     | + 65 Agility         | ReqLv: 4 | 500 gold
5. Mermaid_Tears   | +100 Health/Mana/Strength/Agility | ReqLv: 5 | 850 gold
6. Ambrosia        | +150 All             | ReqLv: 8 | 1000 gold
Choose potion number (0 cancel): 1
Amaryllis_Astra bought potion: Healing_Potion

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 1950
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 2

Armor for sale:
1. Platinum_Shield | DEF:200 | DUR:20 | ReqLv: 1 | 150 gold
2. Breastplate     | DEF:600 | DUR:60 | ReqLv: 3 | 350 gold
3. Full_Body_Armor | DEF:1100 | DUR:110 | ReqLv: 8 | 1000 gold
4. Wizard_Shield   | DEF:1500 | DUR:150 | ReqLv:10 | 1200 gold
5. Guardian_Angel  | DEF:1200 | DUR:120 | ReqLv:10 | 1000 gold
Choose armor number (0 cancel): 1
Amaryllis_Astra bought armor: Platinum_Shield

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 1800
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 1

Weapons for sale:
1. Sword           | DMG: 800 | Hands:1 | Uses:20 | Required Lv: 1 | 500 gold
2. Bow             | DMG: 500 | Hands:2 | Uses:30 | Required Lv: 1 | 300 gold
3. Scythe          | DMG:1100 | Hands:2 | Uses:30 | Required Lv: 6 | 1000 gold
4. Axe             | DMG: 850 | Hands:1 | Uses:20 | Required Lv: 5 | 550 gold
5. TSwords         | DMG:1600 | Hands:2 | Uses:30 | Required Lv: 8 | 1400 gold
6. Dagger          | DMG: 250 | Hands:1 | Uses:20 | Required Lv: 1 | 200 gold
Choose weapon number (0 cancel): 5
Level too low!

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 1800
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 5

Your inventory:
1. Bow             | Type:Weapon   | 150 gold
2. Healing_Potion  | Type:Potion   | 125 gold
3. Platinum_Shield | Type:Armor    | 75 gold
Choose item to sell (0 cancel): 2
Removed: Healing_Potion
Sold Healing_Potion for 125 gold.

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 1925
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 6

Choose hero:
1. Amaryllis_Astra (Lv 1)
2. Skye_Soar (Lv 1)
Select: 2
Now shopping for: Skye_Soar

========================================
Shopping for: Skye_Soar (Lv 1)
Gold: 2500
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 1

Weapons for sale:
1. Sword           | DMG: 800 | Hands:1 | Uses:20 | Required Lv: 1 | 500 gold
2. Bow             | DMG: 500 | Hands:2 | Uses:30 | Required Lv: 1 | 300 gold
3. Scythe          | DMG:1100 | Hands:2 | Uses:30 | Required Lv: 6 | 1000 gold
4. Axe             | DMG: 850 | Hands:1 | Uses:20 | Required Lv: 5 | 550 gold
5. TSwords         | DMG:1600 | Hands:2 | Uses:30 | Required Lv: 8 | 1400 gold
6. Dagger          | DMG: 250 | Hands:1 | Uses:20 | Required Lv: 1 | 200 gold
Choose weapon number (0 cancel): 1
Skye_Soar bought weapon: Sword

========================================
Shopping for: Skye_Soar (Lv 1)
Gold: 2000
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option:1

Weapons for sale:
1. Sword           | DMG: 800 | Hands:1 | Uses:20 | Required Lv: 1 | 500 gold
2. Bow             | DMG: 500 | Hands:2 | Uses:30 | Required Lv: 1 | 300 gold
3. Scythe          | DMG:1100 | Hands:2 | Uses:30 | Required Lv: 6 | 1000 gold
4. Axe             | DMG: 850 | Hands:1 | Uses:20 | Required Lv: 5 | 550 gold
5. TSwords         | DMG:1600 | Hands:2 | Uses:30 | Required Lv: 8 | 1400 gold
6. Dagger          | DMG: 250 | Hands:1 | Uses:20 | Required Lv: 1 | 200 gold
Choose weapon number (0 cancel): 1
Skye_Soar bought weapon: Sword

========================================
Shopping for: Skye_Soar (Lv 1)
Gold: 2000
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 1

Weapons for sale:
1. Sword           | DMG: 800 | Hands:1 | Uses:20 | Required Lv: 1 | 500 gold
2. Bow             | DMG: 500 | Hands:2 | Uses:30 | Required Lv: 1 | 300 gold
3. Scythe          | DMG:1100 | Hands:2 | Uses:30 | Required Lv: 6 | 1000 gold
4. Axe             | DMG: 850 | Hands:1 | Uses:20 | Required Lv: 5 | 550 gold
5. TSwords         | DMG:1600 | Hands:2 | Uses:30 | Required Lv: 8 | 1400 gold
6. Dagger          | DMG: 250 | Hands:1 | Uses:20 | Required Lv: 1 | 200 gold
Choose weapon number (0 cancel): 6
Skye_Soar bought weapon: Dagger

========================================
Shopping for: Skye_Soar (Lv 1)
Gold: 1800
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 7
Leaving the Market...

 _____ ______   ________  ________   
|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [H] [.] [X] [.] [.] [M] [X] [X]  ║
║  [.] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────

Enter command (W/A/S/D/I/E/Q): s
It's safe here... no monsters for now.
 _____ ______   ________  ________   
|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [.] [.] [X] [.] [.] [M] [X] [X]  ║
║  [H] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────

Enter command (W/A/S/D/I/E/Q): w
You sense danger nearby...

Generating monsters for hero level: 1
Monsters have appeared!

Battle Start! Your party encounters 2 monsters!

 Current Party:
1. Amaryllis_Astra | Lv: 1 | HP:1000/1000 | MP: 500/ 500 | STR: 500 | AGI: 500 | DEX: 500 | Gold: 1925
EXP: [█                   ] 5/100
Weapon: None
Armor: None
Spells (0):
  - None

Potions (0):
  - None


2. Skye_Soar       | Lv: 1 | HP:1000/1000 | MP:1000/1000 | STR: 700 | AGI: 400 | DEX: 500 | Gold: 1800
EXP: [█                   ] 5/100
Weapon: None
Armor: None
Spells (0):
  - None

Potions (0):
  - None



Press ENTER to continue...

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 600 | DMG:150 | DEF:250 | Dodge:15%
BigBad-Wolf  | Lvl: 1 | HP: 600 | DMG:150 | DEF:250 | Dodge:15%
 ________  ________  _________  _________  ___       _______           ________  _________  ________  ________  _________        ___       
|\   __  \|\   __  \|\___   ___\\___   ___\\  \     |\  ___ \         |\   ____\|\___   ___\\   __  \|\   __  \|\___   ___\     |\  \      
\ \  \|\ /\ \  \|\  \|___ \  \_\|___ \  \_\ \  \    \ \   __/|        \ \  \___|\|___ \  \_\ \  \|\  \ \  \|\  \|___ \  \_|     \ \  \     
 \ \   __  \ \   __  \   \ \  \     \ \  \ \ \  \    \ \  \_|/__       \ \_____  \   \ \  \ \ \   __  \ \   _  _\   \ \  \       \ \  \    
  \ \  \|\  \ \  \ \  \   \ \  \     \ \  \ \ \  \____\ \  \_|\ \       \|____|\  \   \ \  \ \ \  \ \  \ \  \\  \|   \ \  \       \ \__\   
   \ \_______\ \__\ \__\   \ \__\     \ \__\ \ \_______\ \_______\        ____\_\  \   \ \__\ \ \__\ \__\ \__\\ _\    \ \__\       \|__|   
    \|_______|\|__|\|__|    \|__|      \|__|  \|_______|\|_______|       |\_________\   \|__|  \|__|\|__|\|__|\|__|    \|__|             ___ 
                                                                         \|_________|                                                 |\__\
                                                                                                                                      \|__|

==========================
        ROUND 1
==========================

> Amaryllis_Astra's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 600 | DMG:150 | DEF:250 | Dodge:15%
BigBad-Wolf  | Lvl: 1 | HP: 600 | DMG:150 | DEF:250 | Dodge:15%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 4
Amaryllis_Astra successfully escaped!
The party flees to safety!
You escaped!
You escaped the battle. No rewards gained.
Amaryllis_Astra restored 100% HP/MP.
Skye_Soar       restored 100% HP/MP.
============================

|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [H] [.] [X] [.] [.] [M] [X] [X]  ║
║  [.] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────

Enter command (W/A/S/D/I/E/Q): e

 Choose a hero to shop:
1. Amaryllis_Astra (Lv 1)
2. Skye_Soar (Lv 1)
Choose hero: 1

=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 2

 Available Weapons:
1. Bow | DMG: 500 | Hands:2 | Uses:30/30
Choose weapon to equip (0 = cancel): 1
Equipped 2-handed weapon: Bow

=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 1

===== Equipped Items for Amaryllis_Astra =====
Weapons:
  - Main Hand: Bow (Uses 30/30)

Armor:
  - None

Spells (0):
  - None

Potions (0):
  - None


=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 4

Available Armor:
1. Platinum_Shield | DEF: 200 | Dur:20/20 | Lv:1
Choose armor to equip (0 = cancel): 1
Equipped armor: Platinum_Shield

=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 1

===== Equipped Items for Amaryllis_Astra =====
Weapons:
  - Main Hand: Bow (Uses 30/30)

Armor:
  - Platinum_Shield | DEF:200 | Dur:20/20

Spells (0):
  - None

Potions (0):
  - None


=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 3

Which weapon do you want to unequip?
1. Main Hand
2. Off Hand
3. Cancel
Choose: 1
? Unequipped: Bow

=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 5
Unequipped armor: Platinum_Shield

=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 1

===== Equipped Items for Amaryllis_Astra =====
Weapons:
  - None

Armor:
  - None

Spells (0):
  - None

Potions (0):
  - None


=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 2

 Available Weapons:
1. Bow | DMG: 500 | Hands:2 | Uses:30/30
Choose weapon to equip (0 = cancel): 1
Equipped 2-handed weapon: Bow

=====  EQUIPMENT MENU — Amaryllis_Astra =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 6
Leaving equipment menu...
 _____ ______   ________  ________
|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [H] [.] [X] [.] [.] [M] [X] [X]  ║
║  [.] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────

Enter command (W/A/S/D/I/E/Q): e

 Choose a hero to shop:
1. Amaryllis_Astra (Lv 1)
2. Skye_Soar (Lv 1)
Choose hero: 2

=====  EQUIPMENT MENU — Skye_Soar =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 1

===== Equipped Items for Skye_Soar =====
Weapons:
  - None

Armor:
  - None

Spells (0):
  - None

Potions (0):
  - None


=====  EQUIPMENT MENU — Skye_Soar =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 2

 Available Weapons:
1. Sword | DMG: 800 | Hands:1 | Uses:20/20
2. Dagger | DMG: 250 | Hands:1 | Uses:20/20
Choose weapon to equip (0 = cancel): 2
Equipped in main hand: Dagger

=====  EQUIPMENT MENU — Skye_Soar =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option: 1

===== Equipped Items for Skye_Soar =====
Weapons:
  - Main Hand: Dagger (Uses 20/20)

Armor:
  - None

Spells (0):
  - None

Potions (0):
  - None


=====  EQUIPMENT MENU — Skye_Soar =====
1. View Equipped Items
2. Equip Weapon
3. Unequip Weapon
4. Equip Armor
5. Unequip Armor
6. Exit Equipment Menu
Choose option:6

Leaving equipment menu...
 _____ ______   ________  ________
|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [H] [.] [X] [.] [.] [M] [X] [X]  ║
║  [.] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────

Enter command (W/A/S/D/I/E/Q): s
You sense danger nearby...

Generating monsters for hero level: 1
Monsters have appeared!

Battle Start! Your party encounters 2 monsters!

 Current Party:
1. Amaryllis_Astra | Lv: 1 | HP:1000/1000 | MP: 500/ 500 | STR:1000 | AGI: 500 | DEX: 500 | Gold: 1925
EXP: [█                   ] 5/100
Weapon: [Main] Bow (30/30)
Armor: None
Spells (0):
  - None

Potions (0):
  - None


2. Skye_Soar       | Lv: 1 | HP:1000/1000 | MP:1000/1000 | STR: 950 | AGI: 400 | DEX: 500 | Gold: 1800
EXP: [█                   ] 5/100
Weapon: [Main] Dagger (20/20)
Armor: None
Spells (0):
  - None

Potions (0):
  - None



Press ENTER to continue...


 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 600 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP:1200 | DMG:250 | DEF:350 | Dodge:25%
 ________  ________  _________  _________  ___       _______           ________  _________  ________  ________  _________        ___       
|\   __  \|\   __  \|\___   ___\\___   ___\\  \     |\  ___ \         |\   ____\|\___   ___\\   __  \|\   __  \|\___   ___\     |\  \      
\ \  \|\ /\ \  \|\  \|___ \  \_\|___ \  \_\ \  \    \ \   __/|        \ \  \___|\|___ \  \_\ \  \|\  \ \  \|\  \|___ \  \_|     \ \  \     
 \ \   __  \ \   __  \   \ \  \     \ \  \ \ \  \    \ \  \_|/__       \ \_____  \   \ \  \ \ \   __  \ \   _  _\   \ \  \       \ \  \    
  \ \  \|\  \ \  \ \  \   \ \  \     \ \  \ \ \  \____\ \  \_|\ \       \|____|\  \   \ \  \ \ \  \ \  \ \  \\  \|   \ \  \       \ \__\   
   \ \_______\ \__\ \__\   \ \__\     \ \__\ \ \_______\ \_______\        ____\_\  \   \ \__\ \ \__\ \__\ \__\\ _\    \ \__\       \|__|   
    \|_______|\|__|\|__|    \|__|      \|__|  \|_______|\|_______|       |\_________\   \|__|  \|__|\|__|\|__|\|__|    \|__|             ___ 
                                                                         \|_________|                                                 |\__\
                                                                                                                                      \|__|

==========================
        ROUND 1
==========================

> Amaryllis_Astra's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 600 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP:1200 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. BigBad-Wolf  | HP: 600 | DEF:250 | Dodge:15%
2. WickedWitch  | HP:1200 | DEF:350 | Dodge:25%
> 1
BigBad-Wolf dodged the attack!
Bow uses left: 29

> Skye_Soar's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 600 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP:1200 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. BigBad-Wolf  | HP: 600 | DEF:250 | Dodge:15%
2. WickedWitch  | HP:1200 | DEF:350 | Dodge:25%
> 2
Skye_Soar attacks WickedWitch for 220 damage!
Dagger uses left: 19
BigBad-Wolf hits Skye_Soar for 150 damage! (Raw:150 - Armor:0)
WickedWitch hits Amaryllis_Astra for 250 damage! (Raw:250 - Armor:0)

==========================
        ROUND 2
==========================
Amaryllis_Astra recovered 0 MP.
Skye_Soar recovered 0 MP.


> Amaryllis_Astra's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 600 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 980 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. BigBad-Wolf  | HP: 600 | DEF:250 | Dodge:15%
2. WickedWitch  | HP: 980 | DEF:350 | Dodge:25%
> 1
Amaryllis_Astra attacks BigBad-Wolf for 358 damage!
Bow uses left: 28

> Skye_Soar's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 242 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 980 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. BigBad-Wolf  | HP: 242 | DEF:250 | Dodge:15%
2. WickedWitch  | HP: 980 | DEF:350 | Dodge:25%
> 1
BigBad-Wolf dodged the attack!
Dagger uses left: 18
BigBad-Wolf hits Amaryllis_Astra for 150 damage! (Raw:150 - Armor:0)
WickedWitch hits Skye_Soar for 250 damage! (Raw:250 - Armor:0)

==========================
        ROUND 3
==========================
Amaryllis_Astra recovered 0 MP.
Skye_Soar recovered 0 MP.


> Amaryllis_Astra's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 242 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 980 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> i

=== Party Information ===

 Current Party:
1. Amaryllis_Astra | Lv: 1 | HP: 600/1000 | MP: 500/ 500 | STR:1000 | AGI: 500 | DEX: 500 | Gold: 1925
EXP: [█                   ] 5/100
Weapon: [Main] Bow (28/30)
Armor: None
Spells (0):
  - None

Potions (0):
  - None


2. Skye_Soar       | Lv: 1 | HP: 600/1000 | MP:1000/1000 | STR: 950 | AGI: 400 | DEX: 500 | Gold: 1800
EXP: [█                   ] 5/100
Weapon: [Main] Dagger (18/20)
Armor: None
Spells (0):
  - None

Potions (0):
  - None



Press ENTER to continue...


=== Enemy Information ===

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 242 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 980 | DMG:250 | DEF:350 | Dodge:25%
(Press Enter to continue)
1

> Amaryllis_Astra's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP: 242 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 980 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. BigBad-Wolf  | HP: 242 | DEF:250 | Dodge:15%
2. WickedWitch  | HP: 980 | DEF:350 | Dodge:25%
> 1
Amaryllis_Astra attacks BigBad-Wolf for 354 damage!
Bow uses left: 27
BigBad-Wolf is defeated!

> Skye_Soar's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP:   0 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 980 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. WickedWitch  | HP: 980 | DEF:350 | Dodge:25%
> 1
Skye_Soar attacks WickedWitch for 227 damage!
Dagger uses left: 17
WickedWitch hits Skye_Soar for 250 damage! (Raw:250 - Armor:0)

==========================
        ROUND 4
==========================
Amaryllis_Astra recovered 0 MP.
Skye_Soar recovered 0 MP.


> Amaryllis_Astra's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP:   0 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 753 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. WickedWitch  | HP: 753 | DEF:350 | Dodge:25%
> 1
WickedWitch dodged the attack!
Bow uses left: 26

> Skye_Soar's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP:   0 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 753 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. WickedWitch  | HP: 753 | DEF:350 | Dodge:25%
> 1
Skye_Soar attacks WickedWitch for 229 damage!
Dagger uses left: 16
WickedWitch hits Amaryllis_Astra for 250 damage! (Raw:250 - Armor:0)

==========================
        ROUND 5
==========================
Amaryllis_Astra recovered 0 MP.
Skye_Soar recovered 0 MP.


> Amaryllis_Astra's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP:   0 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 524 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. WickedWitch  | HP: 524 | DEF:350 | Dodge:25%
> 1
Amaryllis_Astra attacks WickedWitch for 254 damage!
Bow uses left: 25

> Skye_Soar's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP:   0 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP: 270 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. WickedWitch  | HP: 270 | DEF:350 | Dodge:25%
> 1
Skye_Soar attacks WickedWitch for 225 damage!
Dagger uses left: 15
WickedWitch hits Skye_Soar for 250 damage! (Raw:250 - Armor:0)

==========================
        ROUND 6
==========================
Amaryllis_Astra recovered 0 MP.
Skye_Soar recovered 0 MP.


> Amaryllis_Astra's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP:   0 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP:  45 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. WickedWitch  | HP:  45 | DEF:350 | Dodge:25%
> 1
WickedWitch dodged the attack!
Bow uses left: 24

> Skye_Soar's turn!

 Enemies:
BigBad-Wolf  | Lvl: 1 | HP:   0 | DMG:150 | DEF:250 | Dodge:15%
WickedWitch  | Lvl: 2 | HP:  45 | DMG:250 | DEF:350 | Dodge:25%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 1

Choose a monster to attack:
1. WickedWitch  | HP:  45 | DEF:350 | Dodge:25%
> 1
Skye_Soar attacks WickedWitch for 234 damage!
Dagger uses left: 14
WickedWitch is defeated!
Victory!

 === Battle Rewards ===
Amaryllis_Astra gained 40 XP!
Amaryllis_Astra gained +100 gold, +40 XP. Restored 100% HP/MP.
Skye_Soar gained 40 XP!
Skye_Soar       gained +100 gold, +40 XP. Restored 100% HP/MP.
============================

 _____ ______   ________  ________
|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [.] [.] [X] [.] [.] [M] [X] [X]  ║
║  [H] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────
Enter command (W/A/S/D/I/E/Q): s
You've arrived at a Market!
You discovered a Market!

 Choose a hero to shop:
1. Amaryllis_Astra (Lv 1)
2. Skye_Soar (Lv 1)
Choose hero: 1

Welcome to the Market!

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 2025
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 4

Spells for sale:


Fire Spell: Reduces enemy DEF by 30% for 3 rounds.
Ice Spell: Reduces enemy DMG by 25% for 3 rounds.
Lightning Spell: Reduces enemy Dodge by 20 for 3 rounds.


1. Flame_Tornado   | Fire       | DMG: 850 | MP:300 | Uses:10 | Lv: 4 | 700 gold
2. Breath_of_Fire  | Fire       | DMG: 450 | MP:100 | Uses:10 | Lv: 1 | 350 gold
3. Heat_Wave       | Fire       | DMG: 600 | MP:150 | Uses:10 | Lv: 2 | 450 gold
4. Lava_Comet      | Fire       | DMG:1000 | MP:550 | Uses:10 | Lv: 7 | 800 gold
5. Hell_Storm      | Fire       | DMG: 950 | MP:600 | Uses:10 | Lv: 3 | 600 gold
6. Snow_Cannon     | Ice        | DMG: 650 | MP:250 | Uses:12 | Lv: 2 | 500 gold
7. Ice_Blade       | Ice        | DMG: 450 | MP:100 | Uses:12 | Lv: 1 | 250 gold
8. Frost_Blizzard  | Ice        | DMG: 850 | MP:350 | Uses:12 | Lv: 5 | 750 gold
9. Arctic_Storm    | Ice        | DMG: 800 | MP:300 | Uses:12 | Lv: 6 | 700 gold
10. Lightning_Dagger | Lightning  | DMG: 500 | MP:150 | Uses: 8 | Lv: 1 | 400 gold
11. Thunder_Blast   | Lightning  | DMG: 950 | MP:400 | Uses: 8 | Lv: 4 | 750 gold
12. Electric_Arrows | Lightning  | DMG: 650 | MP:200 | Uses: 8 | Lv: 5 | 550 gold
13. Spark_Needles   | Lightning  | DMG: 600 | MP:200 | Uses: 8 | Lv: 2 | 500 gold
Choose spell number (0 cancel): 1
Your level is too low!

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 2025
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 4

Spells for sale:


Fire Spell: Reduces enemy DEF by 30% for 3 rounds.
Ice Spell: Reduces enemy DMG by 25% for 3 rounds.
Lightning Spell: Reduces enemy Dodge by 20 for 3 rounds.


1. Flame_Tornado   | Fire       | DMG: 850 | MP:300 | Uses:10 | Lv: 4 | 700 gold
2. Breath_of_Fire  | Fire       | DMG: 450 | MP:100 | Uses:10 | Lv: 1 | 350 gold
3. Heat_Wave       | Fire       | DMG: 600 | MP:150 | Uses:10 | Lv: 2 | 450 gold
4. Lava_Comet      | Fire       | DMG:1000 | MP:550 | Uses:10 | Lv: 7 | 800 gold
5. Hell_Storm      | Fire       | DMG: 950 | MP:600 | Uses:10 | Lv: 3 | 600 gold
6. Snow_Cannon     | Ice        | DMG: 650 | MP:250 | Uses:12 | Lv: 2 | 500 gold
7. Ice_Blade       | Ice        | DMG: 450 | MP:100 | Uses:12 | Lv: 1 | 250 gold
8. Frost_Blizzard  | Ice        | DMG: 850 | MP:350 | Uses:12 | Lv: 5 | 750 gold
9. Arctic_Storm    | Ice        | DMG: 800 | MP:300 | Uses:12 | Lv: 6 | 700 gold
10. Lightning_Dagger | Lightning  | DMG: 500 | MP:150 | Uses: 8 | Lv: 1 | 400 gold
11. Thunder_Blast   | Lightning  | DMG: 950 | MP:400 | Uses: 8 | Lv: 4 | 750 gold
12. Electric_Arrows | Lightning  | DMG: 650 | MP:200 | Uses: 8 | Lv: 5 | 550 gold
13. Spark_Needles   | Lightning  | DMG: 600 | MP:200 | Uses: 8 | Lv: 2 | 500 gold
Choose spell number (0 cancel): 2
Amaryllis_Astra learned a new spell: Breath_of_Fire
Amaryllis_Astra learned spell: Breath_of_Fire

========================================
Shopping for: Amaryllis_Astra (Lv 1)
Gold: 1675
----------------------------------------
1. Buy Weapons
2. Buy Armor
3. Buy Potions
4. Buy Spells
5. Sell Items
6. Change Hero
7. Leave Market
Choose option: 7
Leaving the Market...

 _____ ______   ________  ________   
|\   _ \  _   \|\   __  \|\   __  \
\ \  \\\__\ \  \ \  \|\  \ \  \|\  \
 \ \  \\|__| \  \ \   __  \ \   ____\
  \ \  \    \ \  \ \  \ \  \ \  \___|
   \ \__\    \ \__\ \__\ \__\ \__\
    \|__|     \|__|\|__|\|__|\|__|

╔═══════════════════════════════════╗
║  [H] [.] [X] [.] [.] [M] [X] [X]  ║
║  [.] [M] [X] [M] [.] [.] [.] [X]  ║
║  [M] [X] [M] [.] [M] [X] [.] [.]  ║
║  [.] [.] [.] [.] [X] [.] [.] [X]  ║
║  [M] [.] [.] [.] [X] [.] [M] [M]  ║
║  [M] [.] [X] [.] [X] [.] [.] [M]  ║
║  [.] [M] [.] [M] [.] [.] [M] [X]  ║
║  [.] [M] [.] [.] [X] [X] [M] [.]  ║
╚═══════════════════════════════════╝

Map Instructions:
  [H] = Your Hero
  [.] = Common Area
  [M] = Market
  [X] = Inaccessible

────────── Commands ──────────
 W  → Move Up
 A  → Move Left
 S  → Move Down
 D  → Move Right
 I  → Show Party & Map Info
 E  → Open Equipment Menu
 Q  → Quit Game (You can always quit the game at any time)
────────────────────────────────

Enter command (W/A/S/D/I/E/Q): s
You sense danger nearby...

Generating monsters for hero level: 1
Monsters have appeared!

Battle Start! Your party encounters 2 monsters!

 Current Party:
1. Amaryllis_Astra | Lv: 1 | HP:1000/1000 | MP: 500/ 500 | STR:1000 | AGI: 500 | DEX: 500 | Gold: 1675
EXP: [█████████           ] 45/100
Weapon: [Main] Bow (24/30)
Armor: None
Spells (1):
  - Breath_of_Fire  x10

Potions (0):
  - None


2. Skye_Soar       | Lv: 1 | HP:1000/1000 | MP:1000/1000 | STR: 950 | AGI: 400 | DEX: 500 | Gold: 1900
EXP: [█████████           ] 45/100
Weapon: [Main] Dagger (14/20)
Armor: None
Spells (0):
  - None

Potions (0):
  - None



Press ENTER to continue...


 Enemies:
Chrysophylax | Lvl: 2 | HP:1200 | DMG:200 | DEF:500 | Dodge:20%
Andrealphus  | Lvl: 2 | HP:1200 | DMG:600 | DEF:500 | Dodge:40%
 ________  ________  _________  _________  ___       _______           ________  _________  ________  ________  _________        ___       
|\   __  \|\   __  \|\___   ___\\___   ___\\  \     |\  ___ \         |\   ____\|\___   ___\\   __  \|\   __  \|\___   ___\     |\  \      
\ \  \|\ /\ \  \|\  \|___ \  \_\|___ \  \_\ \  \    \ \   __/|        \ \  \___|\|___ \  \_\ \  \|\  \ \  \|\  \|___ \  \_|     \ \  \     
 \ \   __  \ \   __  \   \ \  \     \ \  \ \ \  \    \ \  \_|/__       \ \_____  \   \ \  \ \ \   __  \ \   _  _\   \ \  \       \ \  \    
  \ \  \|\  \ \  \ \  \   \ \  \     \ \  \ \ \  \____\ \  \_|\ \       \|____|\  \   \ \  \ \ \  \ \  \ \  \\  \|   \ \  \       \ \__\   
   \ \_______\ \__\ \__\   \ \__\     \ \__\ \ \_______\ \_______\        ____\_\  \   \ \__\ \ \__\ \__\ \__\\ _\    \ \__\       \|__|   
    \|_______|\|__|\|__|    \|__|      \|__|  \|_______|\|_______|       |\_________\   \|__|  \|__|\|__|\|__|\|__|    \|__|             ___ 
                                                                         \|_________|                                                 |\__\
                                                                                                                                      \|__|

==========================
        ROUND 1
==========================

> Amaryllis_Astra's turn!

 Enemies:
Chrysophylax | Lvl: 2 | HP:1200 | DMG:200 | DEF:500 | Dodge:20%
Andrealphus  | Lvl: 2 | HP:1200 | DMG:600 | DEF:500 | Dodge:40%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information
> 2

Learned Spells:
1. Breath_of_Fire  | Fire       | MP:100 | DMG:450 | Uses:10 | Lv: 1
Choose spell (0 to cancel): 1

Choose target:
1. Chrysophylax | HP:1200 | DEF:500 | Dodge:20%
2. Andrealphus  | HP:1200 | DEF:500 | Dodge:40%
> 1
MP left: 400
Chrysophylax's defense is reduced!
The flames weaken Chrysophylax's DEF!
Amaryllis_Astra casts Breath_of_Fire dealing 502 damage!
? Breath_of_Fire uses left: 9/10

> Skye_Soar's turn!

 Enemies:
Chrysophylax | Lvl: 2 | HP: 698 | DMG:200 | DEF:350 (-30%) | Dodge:20%
Andrealphus  | Lvl: 2 | HP:1200 | DMG:600 | DEF:500 | Dodge:40%
1. Attack
2. Cast Spell
3. Use Potion
4. Run
I. Show Information


... (If lose)


Skye_Soar attacks Andrealphus for 80 damage!
Dagger uses left: 11
Chrysophylax hits Skye_Soar for 200 damage! (Raw:200 - Armor:0)
Chrysophylax's defense returns to normal.
Andrealphus hits Skye_Soar for 600 damage! (Raw:600 - Armor:0)
 ___            ________  ________  _____ ______   _______           ________  ___      ___ _______   ________          ___       
|\  \          |\   ____\|\   __  \|\   _ \  _   \|\  ___ \         |\   __  \|\  \    /  /|\  ___ \ |\   __  \        |\  \      
\ \  \         \ \  \___|\ \  \|\  \ \  \\\__\ \  \ \   __/|        \ \  \|\  \ \  \  /  / | \   __/|\ \  \|\  \       \ \  \     
 \ \  \         \ \  \  __\ \   __  \ \  \\|__| \  \ \  \_|/__       \ \  \\\  \ \  \/  / / \ \  \_|/_\ \   _  _\       \ \  \    
  \ \__\         \ \  \|\  \ \  \ \  \ \  \    \ \  \ \  \_|\ \       \ \  \\\  \ \    / /   \ \  \_|\ \\ \  \\  \|      \ \__\   
   \|__|          \ \_______\ \__\ \__\ \__\    \ \__\ \_______\       \ \_______\ \__/ /     \ \_______\ \__\\ _\        \|__|   
       ___         \|_______|\|__|\|__|\|__|     \|__|\|_______|        \|_______|\|__|/       \|_______|\|__|\|__|           ___ 
      |\__\                                                                                                                  |\__\
      \|__|                                                                                                                  \|__|


==========================
          GAME OVER 
==========================
Your heroes have all fallen...

1. Restart Game
2. Quit Game
Choose option: 1


#   M a n d H _ L o f V  
 