package myGame;

import java.util.*;

public class Character {

    Random rand = new Random();

    private String name;
    private double hp;
    private double maxHP;
    private double attackPower;
    private double defense;
    private int potions;
    private boolean isDefending;
    private boolean skillOnCooldown = false;
    private boolean isCritHit = false;
    private int enemyAttackCounter = 0;

    //Getter/s and Setter/s
        //For name
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }

        //For HP
        public double getHP() {
            return hp;
        }
        public void setHP(double hp) {
            this.hp = hp;
        }

        //For max HP
        public double getMaxHP() {
            return maxHP;
        }
        public void setMaxHP(double maxHP) {
            this.maxHP = maxHP;
        }

        //For attack power
        public double getAttackPower() {
            return attackPower;
        }
        public void setAttackPower(double attackPower) {
            this.attackPower = attackPower;
        }

        //For defense
        public double getDefense() {
            return defense;
        }
        public void setDefense(double defense) {
            this.defense = defense;
        }

        //For potions
        public int getPotions() {
            return potions;
        }
        public void setPotions(int potions) {
            this.potions = potions;
        }

        //For checking if defending
        public boolean getIsDefending() {
            return isDefending;
        }
        public void setIsDefending(boolean isDefending) {
            this.isDefending = isDefending;
        }

        //For skillOnCooldown
        public boolean getSkillOnCooldown() {
            return skillOnCooldown;
        }
        public void setSkillOnCooldown(boolean skillOnCooldown) {
            this.skillOnCooldown = skillOnCooldown;
        }

        //For enemyAttackCounter
        public int getEnemyAttackCounter() {
            return enemyAttackCounter;
        }
        public void setEnemyAttackCounter(int enemyAttackCounter) {
            this.enemyAttackCounter = enemyAttackCounter;
        }

        //For isCritHit
        public boolean getIsCritHit() {
            return isCritHit;
        }
        public void setIsCritHit(boolean isCritHit) {
            this.isCritHit = isCritHit;
        }

    //Constructor/s
        public Character() {
            this.name = "Unknown";
            this.hp = 100.0;
            this.attackPower = 20.0;
            this.defense = 20.0;
            this.potions = 3;
            this.isDefending = false;
        }
        //Parameterized
        public Character(String name, double hp, double maxHP, double attackPower, double defense, int potions, boolean isDefending) {
            this.name = name;
            this.hp = hp;
            this.maxHP = maxHP;
            this.attackPower = attackPower;
            this.defense = defense;
            this.potions = potions;
            this.isDefending = isDefending;
        }

    //Methods
        public boolean isAlive(double hp) {
            return hp > 0;
        }


}
