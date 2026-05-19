package com.util;

public class ComplexNumber {
    private double real,imaginary;

    public ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public void square(){
        double newReal = (real * real) - (imaginary * imaginary);
        double newImaginary = 2 * real * imaginary;
        this.real = newReal;
        this.imaginary = newImaginary;
    }
    public void add(ComplexNumber other){
        this.real += other.real;
        this.imaginary += other.imaginary;
    }
    public double magnitudeSq(){
        return (real * real) + (imaginary * imaginary);
    }

    public double getReal() {
        return real;
    }

    public double getImaginary() {
        return imaginary;
    }
}
