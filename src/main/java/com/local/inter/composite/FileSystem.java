package com.local.inter.composite;

public interface FileSystem {
    int getSize();
    void printStructure(String indent);
    void delete();
}
