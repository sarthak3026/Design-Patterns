package com.local.inter.prototype;

public class PrototypeMain {
    public static void main(String[] args) {
        EnemyPrototype orcPrototype = new Enemy("Orc", 100, 1.2, true, "Axe");
        EnemyPrototype goblinPrototype = new Enemy("Goblin", 50, 1.8, false, "Dagger");

        Enemy orc1 = (Enemy) orcPrototype.clone();
        Enemy orc2 = (Enemy) orcPrototype.clone();
        Enemy goblin1 = (Enemy) goblinPrototype.clone();

        orc2.setHealth(80);

        System.out.println("Created enemies using Prototype pattern:");
        System.out.println("orc1  = " + orc1);
        System.out.println("orc2  = " + orc2);
        System.out.println("goblin1 = " + goblin1);
    }
}
