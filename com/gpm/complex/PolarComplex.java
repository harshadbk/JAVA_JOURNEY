// 4.2 problem a 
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

class PolarComplex implements Complex {
    double r;
    double theta;

    PolarComplex(double r, double theta) {
        this.r = r;
        this.theta = theta;
    }

    @Override
    public double realPart() {
        return r * Math.cos(theta);
    }

    @Override
    public double imgPart() {
        return r * Math.sin(theta);
    }

    @Override
    public double magnitude() {
        return r;
    }

    @Override
    public double argument() {
        return theta;
    }

    @Override
    public String toString() {
        return r + " * (cos(" + theta + ") + i * sin(" + theta + "))";
    }

    public static void main(String[] args) {
        CartesianComplex cartesianComplex1 = new CartesianComplex(3.0, 4.0);
        CartesianComplex cartesianComplex2 = new CartesianComplex(1.0, 2.0);

        PolarComplex polarComplex1 = new PolarComplex(5.0, Math.PI / 4); // r = 5, theta = π/4
        PolarComplex polarComplex2 = new PolarComplex(2.0, Math.PI / 6); // r = 2, theta = π/6

        Complex sum1 = cartesianComplex1.plus(cartesianComplex2);
        Complex sum2 = polarComplex1.plus(polarComplex2);

        Complex product1 = cartesianComplex1.into(cartesianComplex2);
        Complex product2 = polarComplex1.into(polarComplex2);

        System.out.println("Addition (Cartesian Complex): " + sum1);
        System.out.println("Addition (Polar Complex): " + sum2);
        System.out.println("Multiplication (Cartesian Complex): " + product1);
        System.out.println("Multiplication (Polar Complex): " + product2);
    }
}
