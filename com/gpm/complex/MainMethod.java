package com.gpm.complex;

public class MainMethod {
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
