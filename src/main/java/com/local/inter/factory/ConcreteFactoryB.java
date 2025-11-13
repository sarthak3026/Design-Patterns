package com.local.inter.factory;

public class ConcreteFactoryB extends Factory {
    @Override
    public Product getProduct() {
        return new ProductB();
    }
}
