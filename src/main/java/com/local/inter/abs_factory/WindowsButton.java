package com.local.inter.abs_factory;

public class WindowsButton implements Button {
    @Override
    public void onClick() {
        System.out.println("In windows button");
    }

    @Override
    public void onPaint() {
        System.out.println("In windows button paint");
    }
}
