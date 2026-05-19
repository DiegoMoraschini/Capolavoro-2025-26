package com.main;

import com.util.Renderer;
import com.util.Setting;

import static com.raylib.Colors.RAYWHITE;
import static com.raylib.Raylib.*;

public class MainLoop {

    private final Setting setting;

    public MainLoop() {
        this.setting = Setting.getInstance();
    }

    public void execute() {
        initializeWindow();
        loop();
    }

    private void loop(){

        while(!WindowShouldClose()){
            BeginDrawing();
            ClearBackground(RAYWHITE);

            Renderer.render();

            EndDrawing();
        }
        CloseWindow();
    }

    private void initializeWindow() {
        InitWindow(setting.getWidth(),setting.getHeight(),setting.getName());
        SetTargetFPS(setting.getFPS());
    }
}
