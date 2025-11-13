package com.local.inter.command;

import lombok.Getter;

public class Thermostat {
    @Getter
    private int currentTemperature = 20;

    public void setTemperature(int temp) {
        System.out.println("Thermostat set to " + temp + "°C");
        currentTemperature = temp;
    }
}
