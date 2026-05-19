package com.main;
import com.util.Setting;

public class MandelbrotApp {
    void main() {

        var setting = Setting.getInstance();

        setting.setScreen(1024,960);
        setting.setName("Mandelbrot");
        setting.setFPS(15);
        setting.setMaxIterations(150);

        var app = new MainLoop();
        app.execute();

    }
}


