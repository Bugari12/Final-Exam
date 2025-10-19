
package com.mycompany.saccoforloop;

import java.util.Scanner;

class ConcaveMirror {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter object distance (u, negative for concave mirror) in cm: ");
        double u = input.nextDouble();

        System.out.print("Enter image distance (v) in cm: ");
        double v = input.nextDouble();

        // Calculate focal length
        double f = 1 / ((1/v) + (1/u));

        System.out.println("Calculated focal length: " + f + " cm");

        // Check if mirror is acceptable
        if (f >= 9.0 && f <= 11.0) {
            System.out.println("The concave mirror is acceptable.");
        } else {
            System.out.println("The concave mirror is not acceptable.");
        }
    }
}


