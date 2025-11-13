package com.local.inter.composite;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystem {
    private final String name;
    private final List<FileSystem> fileSystems = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void addItem(FileSystem fileSystemItem) {
        fileSystems.add(fileSystemItem);
    }

    @Override
    public int getSize() {
        int size = 0;
        for(FileSystem fs: fileSystems) {
            size += fs.getSize();
        }
        return size;
    }

    @Override
    public void printStructure(String indent) {
        System.out.println(indent + "+ " + name + "/");
        for(FileSystem fs: fileSystems) {
            fs.printStructure(indent + " ");
        }
    }

    @Override
    public void delete() {
        for (FileSystem item : fileSystems) {
            item.delete();
        }
        System.out.println("Deleting folder: " + name);
    }
}
