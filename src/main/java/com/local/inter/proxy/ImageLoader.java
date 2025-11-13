package com.local.inter.proxy;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ImageLoader implements Image {
    private final String filename;
    private byte[] imageData;

    public ImageLoader(String filename) {
        this.filename = filename;
        loadImage();
    }

    private void loadImage() {
        System.out.println("Loading a new image ----------- processing ----------");
        try {
            Thread.sleep(2000);
            this.imageData = new byte[10*1024*1024];
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Image " + filename + " loaded successfully!!!");
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + filename);
    }

    @Override
    public String getFilename() {
        return filename;
    }
}
