package com.local.inter.observer;

import java.nio.file.attribute.FileTime;

public class ObserverMain {
    public static void main(String[] args) {
        FitnessData data = new FitnessData();
        CalorieTracker calorieTracker = new CalorieTracker();
        ProgressLogger logger = new ProgressLogger();
        GoalNotifier notifier = new GoalNotifier();

        data.registerObserver(calorieTracker);
        data.registerObserver(logger);
        data.registerObserver(notifier);

        data.newFitnessDataPushed(500, 5, 20);
        data.newFitnessDataPushed(9800, 85, 350);
        data.newFitnessDataPushed(10100, 90, 380);

        logger.update(data);
    }
}
