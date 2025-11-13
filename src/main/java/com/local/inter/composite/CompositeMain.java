package com.local.inter.composite;

public class CompositeMain {
    public static void main(String[] args) {
        FileSystem file1 = new File(100, "test.cpp");
        FileSystem file2 = new File(102, "binary.cpp");
        FileSystem file3 = new File( 300, "data.csv");

        Folder folder1 = new Folder("home");
        folder1.addItem(file1);
        folder1.addItem(file3);

        Folder folder2 = new Folder("root");
        folder2.addItem(file2);

        folder1.addItem(folder2);

        System.out.println("---- File Structure ----");
        folder1.printStructure("");

        System.out.println("\nTotal Size: " + folder1.getSize() + " KB");

        System.out.println("\n---- Deleting All ----");
        folder1.delete();
        folder2.delete();
    }
}
