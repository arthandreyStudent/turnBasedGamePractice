package myGame;

import java.util.*;
import main.GameUtils;

public class Player extends Character {

    Random rand = new Random();

    HashMap<Potion, Integer> potionInventory = new HashMap<>();

    //Constructor/s
        public Player() {
            super();
        }
        //Parameterized
        public Player(String name, double hp, double maxHP, double attackPower, double defense, int potions, boolean isDefending, Potion small, Potion medium, Potion large) {
            super(name, hp, maxHP, attackPower, defense, potions, isDefending);

            potionInventory.put(small, 1);
            potionInventory.put(medium, 1);
            potionInventory.put(large, 1);
        }

    //Methods
        public void attack(Enemy enemy) {
            double attackPower = getAttackPower();
            double minCriticalHitChance = 0.05;
            double maxCriticalHitChance = 0.20;
            double minCritMultiplier = 1.5;
            double maxCritMultiplier = 2.0;

            double criticalHitChance = minCriticalHitChance + (maxCriticalHitChance - minCriticalHitChance) * rand.nextDouble();
            boolean crit = rand.nextDouble() < criticalHitChance;

            if (crit) {
                setIsCritHit(true);
                onCriticalHit();
                double critMultiplier = minCritMultiplier + (maxCritMultiplier - minCritMultiplier) * rand.nextDouble();
                attackPower *= critMultiplier;
                GameUtils.delayedPrint(getName() +  " lands a CRITICAL HIT!", 900);
                GameUtils.dramaticPause();
            } else {
                GameUtils.delayedPrint(getName() + " attacks normally.", 500);
            }

            // Calculate damage based on percentage of enemy's current HP + flat base damage
            // This prevents damage from becoming too small as enemy HP gets lower
            double basePercentDamage = enemy.getMaxHP() * (attackPower / 100.0);
            double flatDamage = enemy.getMaxHP() * 0.05; // Add 5% of max HP as flat damage

            // Determine hit zone (head, body, limbs) for more damage variety
            String[] hitZones = {"head", "body", "arms", "legs"};
            String hitZone = hitZones[rand.nextInt(hitZones.length)];
            double hitZoneMultiplier = 1.0;

            // Apply different multipliers based on hit zone
            switch(hitZone) {
                case "head":
                    hitZoneMultiplier = 1.2; // Headshots deal 20% more damage
                    break;
                case "body":
                    hitZoneMultiplier = 1.0; // Normal damage
                    break;
                case "arms":
                    hitZoneMultiplier = 0.8; // 30% less damage
                    break;
                case "legs":
                    hitZoneMultiplier = 0.7; // 20% less damage
                    break;
            }

            double rawDamage = (basePercentDamage + flatDamage) * hitZoneMultiplier;

            GameUtils.delayedPrint(getName() + " has attacked " + enemy.getName() + " and hit the " + hitZone + "!", 600);
            GameUtils.delayedPrint("Damage: " + String.format("%.2f", rawDamage), 500);
            //Show the damage first before applying defense reduction

            // Apply defense reduction if enemy is defending
            if (enemy.getIsDefending()) {
                rawDamage *= (1.0 - enemy.getDefense() / 100.0);
            }

            // Apply the damage
            double newHP = enemy.getHP() - rawDamage;
            newHP = Math.max(0, newHP);
            enemy.setHP(newHP);

            if (enemy.getIsDefending()) {
                GameUtils.delayedPrint(enemy.getName() + " successfully blocks the attack and reduces the damage taken by " + String.format("%.2f", enemy.getDefense()) + "%!", 600);
                enemy.setIsDefending(false);
            }
            GameUtils.delayedPrint("-" + String.format("%.2f", rawDamage) + " HP!", 500);
            GameUtils.delayedPrint(enemy.getName() + " HP Left: " + String.format("%.2f", enemy.getHP()), 500);

            return;
        }

        public void onCriticalHit() {
            if (getSkillOnCooldown()) {
                setSkillOnCooldown(false);
                setEnemyAttackCounter(0);
                GameUtils.delayedPrint("[CRITICAL HIT!] Barbaric Slash is ready to use again!", 600);
            }
        }

        public void defend() {
            setIsDefending(true);
            // Increase defense bonus temporarily when actively defending
            double currentDefense = getDefense();
            setDefense(currentDefense + 15.0); // Add 15% bonus defense when actively defending
            GameUtils.delayedPrint(getName() + " is defending and prepares to block the next attack!", 600);
            GameUtils.delayedPrint("Defense increased temporarily by 15%!", 500);

            return;
        }

        public void heal(double healAmount) {
            double newHP = getHP() + healAmount;
            setHP(Math.min(newHP, getMaxHP()));

            return;
        }

        public void usePotions(Potion potion) {
            int count = potionInventory.getOrDefault(potion, 0);
            if (count <= 0) {
                GameUtils.delayedPrint("No " + potion.getPotionName() + " Potions Left!", 500);
                return;
            }

            // Check if the potion is poisoned (15% chance)
            if (potion.isPoisoned()) {
                // Calculate poison damage
                double poisonDamage = potion.getPoisonDamage(getMaxHP());

                // Apply the damage
                double newHP = getHP() - poisonDamage;
                newHP = Math.max(0, newHP);
                setHP(newHP);

                // Consume the potion
                potionInventory.put(potion, count - 1);

                // Display poison message with dramatic effect
                GameUtils.delayedPrint("OH NO! The " + potion.getPotionName() + " Potion was POISONED!", 800);
                GameUtils.dramaticPause();
                GameUtils.delayedPrint("You feel a burning sensation as the poison courses through your veins!", 700);
                GameUtils.delayedPrint(getName() + " takes " + String.format("%.2f", poisonDamage) + " poison damage!", 600);
                GameUtils.delayedPrint("-" + String.format("%.2f", poisonDamage) + " HP!", 500);
                GameUtils.delayedPrint(getName() + " HP Left: " + String.format("%.2f", getHP()), 500);
            } else {
                // Normal healing process
                double healAmount = potion.getHealAmount(getMaxHP());
                heal(healAmount);
                potionInventory.put(potion, count - 1);

                GameUtils.delayedPrint(getName() + " uses a " + potion.getPotionName() + " Potion and heals " + String.format("%.2f", healAmount) + " HP! (" + potionInventory.get(potion) + " potion/s left!)", 600);
                GameUtils.delayedPrint("+" + String.format("%.2f", healAmount) + " HP!", 500);
            }

            return;
        }

        public void showPotions() {
            GameUtils.delayedPrint("Potions: ", 400);

            // Display potions in ascending order: Small -> Medium -> Large
            for (Potion potion : potionInventory.keySet()) {
                if (potion.getPotionName().equals("Small")) {
                    GameUtils.delayedPrint(potion.getPotionName() + " Potion (x" + potionInventory.get(potion) + " left)", 300);
                }
            }

            for (Potion potion : potionInventory.keySet()) {
                if (potion.getPotionName().equals("Medium")) {
                    GameUtils.delayedPrint(potion.getPotionName() + " Potion (x" + potionInventory.get(potion) + " left)", 300);
                }
            }

            for (Potion potion : potionInventory.keySet()) {
                if (potion.getPotionName().equals("Large")) {
                    GameUtils.delayedPrint(potion.getPotionName() + " Potion (x" + potionInventory.get(potion) + " left)", 300);
                }
            }
        }
}
