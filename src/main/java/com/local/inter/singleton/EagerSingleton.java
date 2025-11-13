package com.local.inter.singleton;

import lombok.Getter;

public class EagerSingleton {
    @Getter
    private static final EagerSingleton instance = new EagerSingleton();
    private EagerSingleton() {}
}
