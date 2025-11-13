package com.local.inter.proxy;

public class ImageProxy implements Image {
    private final String filename;
    private ImageLoader realImage;

    public ImageProxy(String filename) {
        this.filename = filename;
        System.out.println("ImageProxy: Created for \" + fileName + \". Real image not loaded yet.");
    }

    @Override
    public void display() {
        if(realImage == null) {
            System.out.println("ImageProxy: display() requested for " + filename + ". Loading high-resolution image...");
            realImage = new ImageLoader(filename);
        } else {
            System.out.println("ImageProxy: Using cached high-resolution image for " + filename);
        }
        realImage.display();
    }

    @Override
    public String getFilename() {
        return filename;
    }
}
