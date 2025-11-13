package com.local.inter.abs_factory;

public class Application {
    private final Button button;
    private final Checkbox checkbox;

    public Application(GUIFactory factory) {
        this.button = factory.getButton();
        this.checkbox = factory.getCheckbox();
    }

    public void renderUI() {
        button.onPaint();
        checkbox.onPaint();
    }
}
