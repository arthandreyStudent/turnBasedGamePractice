package myGame;

import java.util.*;
import main.GameUtils;

public class Enemy extends Character {

    Random rand = new Random();

    HashMap<Potion, Integer> potionInventory = new HashMap<>();

    //Constructor/s
        public Enemy() {
            super();
        }
        //Parameterized
        public Enemy(String name, double hp, double maxHP, double attackPower, double defense, int potions, boolean isDefending, Potion small, Potion medium, Potion large) {
            super(name, hp, maxHP, attackPower, defense, potions, isDefending);

            potionInventory.put(small, 1);
            potionInventory.put(medium, 1);
            potionInventory.put(large, 1);
        }

    //Methods
        // New method for enemy AI decision making
        public String decideAction() {
            // Calculate health percentage
            double healthPercentage = getHP() / getMaxHP();

            // Initialize probability distributions based on health
            double attackProb, defendProb, potionProb, skillProb;

            if (healthPercentage > 0.7) {
                // When HP is high: aggressive strategy
                attackProb = 0.60;
                defendProb = 0.10;
                potionProb = 0.05;
                skillProb = 0.25;
            } else if (healthPercentage > 0.3) {
                // When HP is medium: balanced strategy
                attackProb = 0.40;
                defendProb = 0.25;
                potionProb = 0.15;
                skillProb = 0.20;
            } else {
                // When HP is low: defensive strategy
                attackProb = 0.25;
                defendProb = 0.30;
                potionProb = 0.35;
                skillProb = 0.10;
            }

            // Adjust potion probability if no potions are available
            boolean hasPotions = false;
            for (Integer count : potionInventory.values()) {
                if (count > 0) {
                    hasPotions = true;
                    break;
                }
            }

            if (!hasPotions) {
                // Redistribute potion probability to other actions
                double redistributeProb = potionProb / 3.0;
                attackProb += redistributeProb;
                defendProb += redistributeProb;
                skillProb += redistributeProb;
                potionProb = 0;
            }

            // Roll for action
            double roll = rand.nextDouble();

            if (roll < attackProb) {
                return "ATTACK";
            } else if (roll < attackProb + defendProb) {
                return "DEFEND";
            } else if (roll < attackProb + defendProb + potionProb) {
                return "POTION";
            } else {
                return "SKILL";
            }
        }

        // Method to select the best potion based on current health
        public Potion selectBestPotion() {
            // Calculate health percentage
            double healthPercentage = getHP() / getMaxHP();

            // Find the strongest potion available
            Potion selected = null;

            if (healthPercentage < 0.3) {
                // When critically low, try to use the largest potion first
                for (Potion potion : potionInventory.keySet()) {
                    if (potionInventory.get(potion) > 0 && potion.getPotionName().equals("Large")) {
                        return potion;
                    }
                }
            }

            // If no large potion or health is not critical, try medium potion
            if (healthPercentage < 0.5) {
                for (Potion potion : potionInventory.keySet()) {
                    if (potionInventory.get(potion) > 0 && potion.getPotionName().equals("Medium")) {
                        return potion;
                    }
                }
            }

            // If no medium potion or health is relatively high, try any potion
            for (Potion potion : potionInventory.keySet()) {
                if (potionInventory.get(potion) > 0) {
                    return potion;
                }
            }

            return null; // No potions available
        }

        public void attack(Player player) {
            double attackPower = getAttackPower();
            double minCriticalHitChance = 0.05;
            double maxCriticalHitChance = 0.20;
            double minCritMultiplier = 1.5;
            double maxCritMultiplier = 2.0;

            double criticalHitChance = minCriticalHitChance + (maxCriticalHitChance - minCriticalHitChance) * rand.nextDouble();
            boolean crit = rand.nextDouble() < criticalHitChance;

            if (crit) {
                setIsCritHit(true);
                double critMultiplier = minCritMultiplier + (maxCritMultiplier - minCritMultiplier) * rand.nextDouble();
                attackPower *= critMultiplier;
                GameUtils.delayedPrint(getName() +  " lands a CRITICAL HIT!", 900);
                GameUtils.dramaticPause();
            } else {
                GameUtils.delayedPrint(getName() + " attacks normally.", 500);
            }

            // Calculate damage based on percentage of player's current HP + flat base damage
            // This prevents damage from becoming too small as player HP gets lower
            double basePercentDamage = player.getMaxHP() * (attackPower / 100.0);
            double flatDamage = player.getMaxHP() * 0.05; // Add 5% of max HP as flat damage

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
                    hitZoneMultiplier = 0.8; // 20% less damage
                    break;
                case "legs":
                    hitZoneMultiplier = 0.7; // 30% less damage
                    break;
            }

            double rawDamage = (basePercentDamage + flatDamage) * hitZoneMultiplier;

            GameUtils.delayedPrint(getName() + " has attacked " + player.getName() + " and hit the " + hitZone + "!", 600);
            GameUtils.delayedPrint("Damage: " + String.format("%.2f", rawDamage), 500);
            //Show the damage first before applying defense reduction

            // Apply defense reduction if player is defending
            if (player.getIsDefending()) {
                rawDamage *= (1.0 - player.getDefense() / 100.0);
            }

            // Apply the damage
            double newHP = player.getHP() - rawDamage;
            newHP = Math.max(0, newHP);
            player.setHP(newHP);

            if (player.getIsDefending()) {
                GameUtils.delayedPrint(player.getName() + " successfully blocks the attack and reduces the damage taken by " + String.format("%.2f", player.getDefense()) + "%!", 600);
                player.setIsDefending(false);
            }
            GameUtils.delayedPrint("-" + String.format("%.2f", rawDamage) + " HP!", 500);
            GameUtils.delayedPrint(player.getName() + " HP Left: " + String.format("%.2f", player.getHP()), 500);

            // Update player's enemy attack counter
            if (player.getSkillOnCooldown()) {
                player.setEnemyAttackCounter(player.getEnemyAttackCounter() + 1);

                if (player.getEnemyAttackCounter() >= 3) {
                    player.setSkillOnCooldown(false);
                    player.setEnemyAttackCounter(0);
                    GameUtils.delayedPrint("Barbaric Slash is ready to use again!", 600);
                }
            }

            return;
        }

        //Called when enemy attack this fighter
        public void onEnemyAttack() {
            // This method is now unused as we're updating the player's counter directly
            return;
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

                // Display poison message
                GameUtils.delayedPrint("UNLUCKY! The " + potion.getPotionName() + " Potion " + getName() + " drank was POISONED!", 800);
                GameUtils.dramaticPause();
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
