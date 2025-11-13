package com.local.inter.abs_factory;

public class WindowsFactory implements GUIFactory {
    @Override
    public Button getButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox getCheckbox() {
        return new WindowsCheckbox();
    }
}
