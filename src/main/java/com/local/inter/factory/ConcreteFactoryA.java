package com.local.inter.factory;

public class ConcreteFactoryA extends Factory {
    @Override
    public Product getProduct() {
        return new ProductA();
    }
}
