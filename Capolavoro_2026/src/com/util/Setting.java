package com.util;

public class Setting {
    private static Setting instance;
    public static Setting getInstance(){
        if(instance == null){
            instance = new Setting();
        }
        return instance;
    }
    private Setting(){}

    private int width = 400, height = 300, FPS = 120,maxIterations = 10;
    private String name = "app";

    public void setScreen(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFPS(int FPS) {
        this.FPS = FPS;
    }

    public void setMaxIterations(int maxIterations) {
        this.maxIterations = maxIterations;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getFPS() {
        return FPS;
    }

    public String getName() {
        return name;
    }

    public int getMaxIterations() {
        return maxIterations;
    }
}
