package myGame.characters;

import myGame.*;
import main.GameUtils;

public class Fighter extends Player {

//    ======= Fighter Class Stats =======
//
//    Class: Fighter
//    Max HP: 100.0
//    Attack Power: 25.0%
//    Defense: 25.0%
//    Potions: 3
//
//    Special Skill:  Barbaric Slash
//    Description: When casting this skill, gains 25.0% defense and 32.5% attack power. Can be reused
//    again after the enemy attacks 3 times or inflicts a Critical Hit.

//Constructors
    public Fighter() {
        super();
    }
    //Parameterized
    public Fighter(String name, double hp, double maxHP, double attackPower, double defense, int potions, boolean isDefending, Potion small, Potion medium, Potion large) {
        super(name, hp, maxHP, attackPower, defense, potions, isDefending, small, medium, large);
    }

//Methods
    public void barbaricSlash(Enemy enemy) {

        // Save original stats
        double originalAttackPower = getAttackPower();
        double originalDefense = getDefense();

        GameUtils.delayedPrint(getName() + " has used Barbaric Slash!", 700);
        GameUtils.dramaticPause();

        // Boosts defense and attack power
        setDefense(originalDefense + 25.0); // Add 25% defense boost
        GameUtils.delayedPrint("Defense increased temporarily by 25%! (+" + String.format("%.2f", 25.0) + "%)", 500);
        GameUtils.delayedPrint("Total defense: " + String.format("%.2f", getDefense()) + "%", 500);

        setAttackPower(originalAttackPower + 32.5);
        GameUtils.delayedPrint("Attack power increased temporarily by 32.5%! (+" + String.format("%.2f", 32.5) + "%)", 500);
        GameUtils.delayedPrint("Total attack power: " + String.format("%.2f", getAttackPower()) + "%", 500);
        GameUtils.dramaticPause();

        attack(enemy);

        // Restore original stats
        setAttackPower(originalAttackPower);
        setDefense(originalDefense);

        //Put on cooldown
        setSkillOnCooldown(true);
        setEnemyAttackCounter(0);   //Resets enemy attack counter back to 0

        return;
    }


}
