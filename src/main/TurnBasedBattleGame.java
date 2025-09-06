package main;

import myGame.*;
import myGame.characters.*;
import myGame.enemies.*;

import java.util.*;

public class TurnBasedBattleGame {
    public static void main(String[] args) {

        Potion smallHealPotion = new Potion("Small", 0.20, 0.35);
        Potion mediumHealPotion = new Potion("Medium", 0.35, 0.45);
        Potion largeHealPotion = new Potion("Large", 0.45, 0.55);

        Fighter fighter = new Fighter(
                "Askkelad", 100.0, 100.0, 25.0, 25.0, 3, false, smallHealPotion, mediumHealPotion, largeHealPotion
        );

        Goblin goblin = new Goblin(
                "Varg", 80.0, 80.0, 15.0, 15.0, 3, false, smallHealPotion, mediumHealPotion, largeHealPotion
        );

        Scanner sc = new Scanner(System.in);

        GameUtils.delayedPrint("A wild " + goblin.getName() + " appears!", 1200);
        GameUtils.dramaticPause();

        //Game loop
        while (fighter.isAlive(fighter.getHP()) && goblin.isAlive(goblin.getHP())) {
            GameUtils.delayedPrint("\n" + fighter.getName() + " HP: " + String.format("%.2f", fighter.getHP()) + "/" + String.format("%.2f", fighter.getMaxHP()), 500);
            GameUtils.delayedPrint(goblin.getName() + " HP: " + String.format("%.2f", goblin.getHP()) + "/" + String.format("%.2f", goblin.getMaxHP()), 500);
            GameUtils.delayedPrint("\n" + "Choose an action:", 300);
            GameUtils.delayedPrint("1. Attack", 300);
            GameUtils.delayedPrint("2. Defend", 300);
            GameUtils.delayedPrint("3. Use Potion", 300);
            // Dynamic Barbaric Slash status
            if (fighter.getSkillOnCooldown()) {
                GameUtils.delayedPrint("4. Special Skill (Barbaric Slash) [STILL IN COOLDOWN, Enemy Attack: " + fighter.getEnemyAttackCounter() + "/3]", 300);
            } else if (fighter.getIsCritHit()) {
                GameUtils.delayedPrint("4. Special Skill (Barbaric Slash) [READY TO USE!, Landed a Crit Hit]", 300);
                fighter.setIsCritHit(false); // Reset after displaying
            } else if (fighter.getEnemyAttackCounter() >= 3) {
                GameUtils.delayedPrint("4. Special Skill (Barbaric Slash) [READY TO USE!, Enemy Attack: 3/3]", 300);
            } else {
                GameUtils.delayedPrint("4. Special Skill (Barbaric Slash) [READY TO USE!]", 300);
            }
            System.out.print(": ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    fighter.attack(goblin);
                    break;
                case 2:
                    fighter.defend();
                    break;
                case 3:
                    GameUtils.delayedPrint("Available potions to use:", 400);
                    fighter.showPotions();
                    GameUtils.delayedPrint("Choose a potion to use (1 for Small, 2 for Medium, 3 for Large):", 400);

                    int potionChoice = sc.nextInt();
                    Potion chosenPotion = null;
                    switch (potionChoice) {
                        case 1:
                            chosenPotion = smallHealPotion;
                            break;
                        case 2:
                            chosenPotion = mediumHealPotion;
                            break;
                        case 3:
                            chosenPotion = largeHealPotion;
                            break;
                        default:
                            GameUtils.delayedPrint("Invalid potion choice.", 400);
                            continue;
                    }
                    fighter.usePotions(chosenPotion);
                    break;
                case 4:
                    if (fighter.getSkillOnCooldown()) {
                        GameUtils.delayedPrint("Barbaric Slash is still on cooldown! Cannot use it now.", 700);
                        continue; // Go back to the beginning of the game loop
                    }
                    fighter.barbaricSlash(goblin);
                    break;
                default:
                    GameUtils.delayedPrint("Invalid choice. Try again.", 400);
                    continue;
            }

            if (goblin.getHP() > 0) {
                // Use the AI to determine goblin's action instead of always using sneakyStrike
                goblin.performAction(fighter);
            }

            if (!fighter.isAlive(fighter.getHP())) {
                GameUtils.dramaticPause();
                GameUtils.delayedPrint(fighter.getName() + " has been defeated! Game Over.", 1200);
                break;
            } else if (!goblin.isAlive(goblin.getHP())) {
                GameUtils.dramaticPause();
                GameUtils.delayedPrint(goblin.getName() + " has been defeated! You win!", 1200);
                break;
            }
        }
    }
}
