package com.local.inter.observer;

public class ProgressLogger implements FitnessDataObserver {
    @Override
    public void update(FitnessData fitnessData) {
        System.out.println("Logger → Saving to DB: Steps=" + fitnessData.getSteps() +
                ", ActiveMinutes=" + fitnessData.getActiveMinutes() +
                ", Calories=" + fitnessData.getCalories());
    }
}
