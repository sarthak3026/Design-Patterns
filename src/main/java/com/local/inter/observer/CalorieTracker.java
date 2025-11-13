package com.local.inter.observer;

public class CalorieTracker implements FitnessDataObserver {
    @Override
    public void update(FitnessData fitnessData) {
        System.out.println("Live Display → Steps: " + fitnessData.getSteps() +
                " | Active Minutes: " + fitnessData.getActiveMinutes() +
                " | Calories: " + fitnessData.getCalories());
    }
}
