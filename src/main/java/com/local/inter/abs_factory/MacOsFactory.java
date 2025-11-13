package com.local.inter.abs_factory;

public class MacOsFactory implements GUIFactory {
    @Override
    public Button getButton() {
        return new MacButton();
    }

    @Override
    public Checkbox getCheckbox() {
        return new MacCheckbox();
    }
}
