package com.local.inter.cor;

public class DebugLogger extends Logger {
    DebugLogger(Logger logger) {
        super(logger);
    }

    @Override
    public void log(int logLevel, String message) {
        if(logLevel == DEBUG) {
            System.out.println(logLevel + " message");
        } else {
            super.log(logLevel, message);
        }
    }
}
