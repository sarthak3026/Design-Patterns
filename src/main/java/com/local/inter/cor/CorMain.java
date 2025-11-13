package com.local.inter.cor;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class CorMain {
    public static void main(String[] args) {
        Logger logger = new InfoLogger(new DebugLogger(new ErrorLogger(null)));
        logger.log(Logger.ERROR, "exception happened");
        logger.log(Logger.DEBUG, "debug happened");
        logger.log(Logger.ERROR, "error happened");
    }
}