package com.local.inter.cor;

public class ErrorLogger extends Logger {
    ErrorLogger(Logger logger) {
        super(logger);
    }

    @Override
    public void log(int logLevel, String message) {
        if(logLevel == ERROR) {
            System.out.println(logLevel + " message");
        } else {
            super.log(logLevel, message);
        }
    }
}
