package com.local.inter.facade;

public class FacadeMain {
    public static void main(String[] args) {
        DeploymentFacade deploymentFacade = new DeploymentFacade();
        deploymentFacade.deployApplication("main", "prod.server.example.com");
    }
}
