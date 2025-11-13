package com.local.inter.facade;

import lombok.extern.slf4j.Slf4j;

public class VersionControlSystem {
    public void pullLatestChanges(String branch) {
        System.out.println("Pulling latest changes!!!");
    }

    private void simulateDelay() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
