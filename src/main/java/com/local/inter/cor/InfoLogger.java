package com.local.inter.cor;

public class InfoLogger extends Logger {
    InfoLogger(Logger logger) {
        super(logger);
    }

    @Override
    public void log(int logLevel, String message) {
        if(logLevel == INFO) {
            System.out.println(logLevel + " message");
        } else {
            super.log(logLevel, message);
        }
    }
}
