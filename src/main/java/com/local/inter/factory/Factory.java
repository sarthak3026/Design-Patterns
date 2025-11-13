package com.local.inter.factory;

public abstract class Factory {
    public abstract Product getProduct();
    public void display() {
        Product product = getProduct();
        product.display();
    }
}
