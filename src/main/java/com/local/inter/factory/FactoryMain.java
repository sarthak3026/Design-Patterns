package com.local.inter.factory;

public class FactoryMain {
    public static void main(String[] args) {
        Factory factory;

        factory = new ConcreteFactoryA();
        factory.display();

        factory = new ConcreteFactoryB();
        factory.display();
    }
}
