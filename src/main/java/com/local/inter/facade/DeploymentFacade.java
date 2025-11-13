package com.local.inter.facade;

public class DeploymentFacade {
    private VersionControlSystem vcs = new VersionControlSystem();
    private BuildSystem buildSystem = new BuildSystem();
    private TestingFramework testingFramework = new TestingFramework();
    private DeploymentTarget deploymentTarget = new DeploymentTarget();

    public Boolean deployApplication(String branch, String serverAddress) {
        System.out.println("FACADE: --- Initiating FULL DEPLOYMENT for branch: " + branch + " to " + serverAddress + " ---");
        boolean success = true;
        try {
            vcs.pullLatestChanges(branch);
            if(!buildSystem.compile()) {
                System.out.println("Build Failed for the pipeline!!!");
                return false;
            }
            String artifactId = buildSystem.getArtifactId();
            if (!testingFramework.runUnitTests()) {
                System.err.println("FACADE: DEPLOYMENT FAILED - Unit tests failed.");
                return false;
            }
            if (!testingFramework.runIntegrationTests()) {
                System.err.println("FACADE: DEPLOYMENT FAILED - Integration tests failed.");
                return false;
            }
            deploymentTarget.transferArtifact(artifactId, serverAddress);
            deploymentTarget.activateNewVersion(serverAddress);
        } catch (Exception e) {
            System.err.println("FACADE: DEPLOYMENT FAILED - An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
            success = false;
        }
        return success;
    }
}
