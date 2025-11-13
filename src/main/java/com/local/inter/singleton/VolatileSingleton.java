package com.local.inter.singleton;

public class VolatileSingleton {
    private static VolatileSingleton volatileSingleton;
    private VolatileSingleton() {}
    public static VolatileSingleton getInstance() {
        if(volatileSingleton == null) {
            synchronized (VolatileSingleton.class) {
                if(volatileSingleton == null) {
                    volatileSingleton = new VolatileSingleton();
                }
            }
        }
        return volatileSingleton;
    }
}
