
package com.mycompany.question4;

public class BabyMealSchedule {
    public static void main(String[] args) {
        double porridgeLiters = 2.0;
        double milkLiters = 2.0;
        double cup = 0.5;

        int porridgeServings = (int)(porridgeLiters / cup);
        int milkServings = (int)(milkLiters / cup);

        int porridgeTime = porridgeServings * 45; // in minutes
        int milkTime = milkServings * 30;         // in minutes

        System.out.println("Time to finish porridge: " + porridgeTime + " minutes");
        System.out.println("Time to finish milk: " + milkTime + " minutes");
    }
}

