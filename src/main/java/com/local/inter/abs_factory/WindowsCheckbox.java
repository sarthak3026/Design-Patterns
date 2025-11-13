package com.local.inter.abs_factory;

public class WindowsCheckbox implements Checkbox {
    @Override
    public void onSelect() {
        System.out.println("In Windows checkbox");
    }

    @Override
    public void onPaint() {
        System.out.println("In windows paint");
    }
}
