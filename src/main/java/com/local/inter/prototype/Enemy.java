package com.local.inter.prototype;

import lombok.Setter;

public class Enemy implements EnemyPrototype {
    @Setter
    private int health;
    private String type;
    private double speed;
    private boolean armored;
    private String weapon;

    public Enemy(String type, int health, double speed, boolean armored, String weapon) {
        this.type = type;
        this.health = health;
        this.speed = speed;
        this.armored = armored;
        this.weapon = weapon;
    }

    @Override
    public EnemyPrototype clone() {
        return new Enemy(type, health, speed, armored, weapon);
    }
}
