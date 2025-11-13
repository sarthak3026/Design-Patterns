package com.local.inter.abs_factory;

public class AbstractFactoryMain {
    public static void main(String[] args) {
        String os = System.getProperty("os.name");
        GUIFactory factory = null;
        if(os.contains("Windows")) {
            factory = new WindowsFactory();
        } else {
            factory = new MacOsFactory();
        }
        Application application = new Application(factory);
        application.renderUI();
    }
}
