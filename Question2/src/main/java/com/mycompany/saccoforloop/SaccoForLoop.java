

package com.mycompany.saccoforloop;

import java.util.Scanner;

public class SaccoForLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double rate = 0.05; // 5% interest
        System.out.print("Enter number of teachers: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("\nTeacher " + i + ":");
            System.out.print("Enter principal amount deposited (UGX): ");
            double principal = input.nextDouble();

            System.out.print("Enter time in years: ");
            int time = input.nextInt();

            double investmentValue = principal * (1 + rate * time);

            System.out.println("Value of investment after " + time + " years = " + investmentValue + " UGX");
        }

        input.close();
    }
}

