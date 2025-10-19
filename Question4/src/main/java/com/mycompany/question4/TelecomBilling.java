
package com.mycompany.question4;


public class TelecomBilling {
    public static void main(String[] args) {
        double load = 10000;
        double serviceCharge = 0.1 * load;
        double balance = load - serviceCharge;

        int callDurationSeconds = 5 * 60; // 5 minutes
        double callCost = callDurationSeconds * 200;

        balance -= callCost;

        System.out.println("Balance after service charge and call: UGX " + balance);
    }
}
