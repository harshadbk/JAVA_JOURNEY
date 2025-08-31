
package com.gpm.complex;

import java.util.*;

interface Complex {
    
    double realPart();

    double imgPart();

    double magnitude();

    double argument();

    default Complex plus(Complex other) {
        double real = this.realPart() + other.realPart();
        double imaginary = this.imgPart() + other.imgPart();
        return new ComplexNum(real, imaginary);
    }

    default Complex minus(Complex other) {
        double real = this.realPart() - other.realPart();
        double imaginary = this.imgPart() - other.imgPart();
        return new ComplexNum(real, imaginary);
    }

    default Complex into(Complex other) {
        double real = this.realPart() * other.realPart() - this.imgPart() * other.imgPart();
        double imaginary = this.realPart() * other.imgPart() + this.imgPart() * other.realPart();
        return new ComplexNum(real, imaginary);
    }

    default Complex divideBy(Complex other) {
        double denominator = other.realPart() * other.realPart() + other.imgPart() * other.imgPart();
        double real = (this.realPart() * other.realPart() + this.imgPart() * other.imgPart()) / denominator;
        double imaginary = (this.imgPart() * other.realPart() - this.realPart() * other.imgPart()) / denominator;
        return new ComplexNum(real, imaginary);
    }
}

class ComplexNum implements Complex {
    private double real;
    private double imaginary;

    public ComplexNum(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    @Override
    public double realPart() {
        return real;
    }

    @Override
    public double imgPart() {
        return imaginary;
    }

    @Override
    public double magnitude() {
        return Math.sqrt(real * real + imaginary * imaginary);
    }

    @Override
    public double argument() {
        return Math.atan2(imaginary, real);
    }
}

class ComplexNumber {
    public static void main(String[] args) {
        Complex c1 = new ComplexNum(3.0, 4.0);
        Complex c2 = new ComplexNum(1.0, 2.0);

        System.out.println("Complex Number 1: Real Part = " + c1.realPart() + ", Imaginary Part = " + c1.imgPart());
        System.out.println("Complex Number 2: Real Part = " + c2.realPart() + ", Imaginary Part = " + c2.imgPart());

        Complex sum = c1.plus(c2);
        Complex difference = c1.minus(c2);
        Complex product = c1.into(c2);
        Complex quotient = c1.divideBy(c2);

        System.out.println("Sum: Real Part = " + sum.realPart() + ", Imaginary Part = " + sum.imgPart());
        System.out.println(
                "Difference: Real Part = " + difference.realPart() + ", Imaginary Part = " + difference.imgPart());
        System.out.println("Product: Real Part = " + product.realPart() + ", Imaginary Part = " + product.imgPart());
        System.out.println("Quotient: Real Part = " + quotient.realPart() + ", Imaginary Part = " + quotient.imgPart());

        System.out.println("Magnitude of Complex Number 1: " + c1.magnitude());
        System.out.println("Argument of Complex Number 1: " + c1.argument());
    }
}