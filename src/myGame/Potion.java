package myGame;

import java.util.*;

public class Potion {

    private String potionName;
    private double minHealPercentage;
    private double maxHealPercentage;
    private double poisonChance = 0.15; // 15% chance of getting a poison potion
    private double poisonDamagePercentage = 0.2; // Poison deals 20% of max HP as damage

    Random rand = new Random();

    //Constructors
        public Potion() {
            this.potionName = "Unknown Potion";
            this.minHealPercentage = 0.0;
            this.maxHealPercentage = 0.0;
        }
        //Parameterized
        public Potion(String potionName, double minHealPercentage, double maxHealPercentage) {
            this.potionName = potionName;
            this.minHealPercentage = minHealPercentage;
            this.maxHealPercentage = maxHealPercentage;
        }

    //Getters and Setters
        //For name
        public String getPotionName() {
            return potionName;
        }
        public void setPotionName(String potionName) {
            this.potionName = potionName;
        }
        //For minHealPercentage
        public double getMinHealPercentage() {
            return minHealPercentage;
        }
        public void setMinHealPercentage(double minHealPercentage) {
            this.minHealPercentage = minHealPercentage;
        }
        //For maxHealPercentage
        public double getMaxHealPercentage() {
            return maxHealPercentage;
        }
        public void setMaxHealPercentage(double maxHealPercentage) {
            this.maxHealPercentage = maxHealPercentage;
        }

        //For poisonChance
        public double getPoisonChance() {
            return poisonChance;
        }
        public void setPoisonChance(double poisonChance) {
            this.poisonChance = poisonChance;
        }

        //For poisonDamagePercentage
        public double getPoisonDamagePercentage() {
            return poisonDamagePercentage;
        }
        public void setPoisonDamagePercentage(double poisonDamagePercentage) {
            this.poisonDamagePercentage = poisonDamagePercentage;
        }

    //Methods
        public double getHealAmount(double maxHP) {
            double healPercent = getMinHealPercentage() + (getMaxHealPercentage() - getMinHealPercentage()) * rand.nextDouble();

            return maxHP * healPercent;
        }

        // Check if potion is poisoned based on random chance
        public boolean isPoisoned() {
            return rand.nextDouble() < poisonChance;
        }

        // Get poison damage amount based on character's max HP
        public double getPoisonDamage(double maxHP) {
            return maxHP * poisonDamagePercentage;
        }
}
