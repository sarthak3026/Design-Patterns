package com.local.inter.command;

public class CommandMain {
    public static void main(String[] args) {
        Light light = new Light();
        Thermostat thermostat = new Thermostat();

        Command lightOnController = new LightCommand(light);
        Command thermostatController = new ThermostatCommand(thermostat, 22);

        SmartButton smartButton = new SmartButton();
        smartButton.setCommand(lightOnController);
        smartButton.press();
        smartButton.undoLast();

        smartButton.setCommand(thermostatController);
        smartButton.press();
    }
}
