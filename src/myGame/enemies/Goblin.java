package myGame.enemies;

import myGame.*;
import main.GameUtils;

public class Goblin extends Enemy{

//    ======= Goblin Class Stats =======
//
//    Class: Goblin
//    Max HP: 80.0
//    Attack Power: 15.0%    Will get stronger over time.
//    Defense: 15.0%     Will get tougher over time.
//    Potions: 3
//
//    Special Skill:  Sneaky Strike
//    Description: When casting this skill, has a 37% chance to strike twice. Can be reused randomly after each attack.

//Constructors
    public Goblin() {
        super();
    }
    //Parameterized
    public Goblin(String name, double hp, double maxHP, double attackPower, double defense, int potions, boolean isDefending, Potion small, Potion medium, Potion large) {
        super(name, hp, maxHP, attackPower, defense, potions, isDefending, small, medium, large);
    }

//Method/s
    // Method to perform a randomly selected action
    public void performAction(Player player) {
        String action = decideAction();

        GameUtils.delayedPrint("\n" + getName() + " is thinking...", 700);
        GameUtils.dramaticPause();

        switch(action) {
            case "ATTACK":
                GameUtils.delayedPrint(getName() + " decides to attack!", 500);
                attack(player);
                break;
            case "DEFEND":
                GameUtils.delayedPrint(getName() + " decides to defend!", 500);
                defend();
                break;
            case "POTION":
                GameUtils.delayedPrint(getName() + " decides to use a potion!", 500);
                Potion selectedPotion = selectBestPotion();
                if (selectedPotion != null) {
                    usePotions(selectedPotion);
                } else {
                    // Fallback if no potions are available despite the selection
                    GameUtils.delayedPrint(getName() + " searches for a potion but has none left!", 600);
                    attack(player); // Default to attack if no potions
                }
                break;
            case "SKILL":
                GameUtils.delayedPrint(getName() + " decides to use Sneaky Strike!", 500);
                sneakyStrike(player);
                break;
        }
    }

    public void sneakyStrike(Player player) {
        double chance = 0.37;
        boolean strikeTwice = Math.random() < chance;

        GameUtils.delayedPrint(getName() + " attempts to use Sneaky Strike!", 600);
        GameUtils.dramaticPause();

        //First attack
        attack(player);

        if (strikeTwice) {
            GameUtils.delayedPrint(getName() + " successfully lands a second strike with Sneaky Strike!", 800);
            attack(player);
        } else {
            GameUtils.delayedPrint(getName() + " fails to land a second strike with Sneaky Strike.", 600);
        }

        return;
    }
}
