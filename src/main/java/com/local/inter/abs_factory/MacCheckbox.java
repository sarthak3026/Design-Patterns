package com.local.inter.abs_factory;

public class MacCheckbox implements Checkbox {
    @Override
    public void onSelect() {
        System.out.println("In mac os checkbox");
    }

    @Override
    public void onPaint() {
        System.out.println("In mac os checkbox paint");
    }
}
