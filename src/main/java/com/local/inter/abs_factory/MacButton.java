package com.local.inter.abs_factory;

public class MacButton implements Button {
    @Override
    public void onClick() {
        System.out.println("In mac button");
    }

    @Override
    public void onPaint() {
        System.out.println("In mac paint button");
    }
}
