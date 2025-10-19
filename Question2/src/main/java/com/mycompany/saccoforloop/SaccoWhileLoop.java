
package com.mycompany.saccoforloop;

import java.util.Scanner;

public class SaccoWhileLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double rate = 0.05;
        System.out.print("Enter number of teachers: ");
        int n = input.nextInt();

        int i = 1;
        while (i <= n) {
            System.out.println("\nTeacher " + i + ":");
            System.out.print("Enter principal amount deposited (UGX): ");
            double principal = input.nextDouble();

            System.out.print("Enter time in years: ");
            int time = input.nextInt();

            double investmentValue = principal * (1 + rate * time);

            System.out.println("Value of investment after " + time + " years = " + investmentValue + " UGX");

            i++;
        }

        input.close();
    }
}
