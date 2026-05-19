package com.util;

import java.util.stream.IntStream;
import static com.raylib.Colors.BLACK;
import static com.raylib.Raylib.*;

public class Renderer {
    static private final Setting setting = Setting.getInstance();;

    public static void render() {
        var min = new ComplexNumber(-2.0, -1.2);
        var max = new ComplexNumber(1.0, 1.2);

        int width = setting.getWidth();
        int height = setting.getHeight();
        int pixelNumber = width * height;
        int maxIter = setting.getMaxIterations();

        Color[] colors = new Color[pixelNumber];
        IntStream.range(0, pixelNumber).parallel().forEach(index -> {
            int x = index % width;
            int y = index / width;

            double cReal = min.getReal() + ((double) x / width) * (max.getReal() - min.getReal());
            double cImag = min.getImaginary() + ((double) y / height) * (max.getImaginary() - min.getImaginary());

            int iteration = calculateEscapedTime(new ComplexNumber(cReal, cImag));

            if (iteration == maxIter) {
                colors[index] = BLACK;
            } else {
                float t = (float) iteration / maxIter;
                int hue = (int) (360 * t);
                colors[index] = ColorFromHSV(hue, 0.8f, 0.8f);
            }
        });

        for (int i = 0; i < pixelNumber; i++) {
            int x = i % width;
            int y = i / width;
            DrawPixel(x, y, colors[i]);
        }
    }


    private static int calculateEscapedTime(ComplexNumber c) {
        ComplexNumber z = new ComplexNumber(0,0);
        int time = 0;
        while (time < setting.getMaxIterations() && z.magnitudeSq() <= 4.0){
            z.square();
            z.add(c);
            time++;
        }
        return time;
    }
}
