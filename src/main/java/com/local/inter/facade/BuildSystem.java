package com.local.inter.facade;

public class BuildSystem {
    public Boolean compile() {
        System.out.println("Starting the build");
        simulateDelay();
        System.out.println("Build Successful!!!");
        return true;
    }

    public String getArtifactId() {
        String path = "/spapi/build.jar";
        System.out.println("BuildSystem: Artifact located at " + path);
        return path;
    }

    private void simulateDelay() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
