package com.gpm.complex;

class CartesianComplex implements Complex {
    double real;
    double img;

    CartesianComplex(double real, double img) {
        this.real = real;
        this.img = img;
    }

    @Override
    public double realPart() {
        return real;
    }

    @Override
    public double imgPart() {
        return img;
    }

    @Override
    public double magnitude() {
        return Math.sqrt(real * real + img * img);
    }

    @Override
    public double argument() {
        return Math.atan2(img, real);
    }

    @Override
    public String toString() {
        return real + (img >= 0 ? " + " : " - ") + Math.abs(img) + "i";
    }
}