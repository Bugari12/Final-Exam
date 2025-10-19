
package com.mycompany.gymarea;

import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        String active = "Gym";

        System.out.println("=== Welcome to Speke Apartments Management System ===");

        while (true) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON a light (1–3)");
            System.out.println("Z – Switch OFF a light (1–3)");
            System.out.println("R – Report status");
            System.out.println("Q – Quit program");
            System.out.print("Enter your choice: ");

            String choice = input.next().toUpperCase();

            switch (choice) {
                case "S":
                    System.out.print("Select area (G = Gym, P = Swimming): ");
                    String area = input.next().toUpperCase();
                    if (area.equals("G")) {
                        active = "Gym";
                    } else if (area.equals("P")) {
                        active = "Swimming";
                    } else {
                        System.out.println(" Invalid area! Please enter G or P.");
                    }
                    break;

                case "W":
                    System.out.print("Enter number of occupants to add: ");
                    int add = input.nextInt();
                    if (active.equals("Gym")) gym.addOccupants(add);
                    else pool.addOccupants(add);
                    break;

                case "X":
                    System.out.print("Enter number of occupants to remove: ");
                    int rem = input.nextInt();
                    if (active.equals("Gym")) gym.removeOccupants(rem);
                    else pool.removeOccupants(rem);
                    break;

                case "Y":
                    System.out.print("Enter light number (1–3) to turn ON: ");
                    int on = input.nextInt();
                    if (on < 1 || on > 3) {
                        System.out.println(" Invalid light number!");
                        break;
                    }
                    if (active.equals("Gym")) gym.switchOnLight(on);
                    else pool.switchOnLight(on);
                    break;

                case "Z":
                    System.out.print("Enter light number (1–3) to turn OFF: ");
                    int off = input.nextInt();
                    if (off < 1 || off > 3) {
                        System.out.println(" Invalid light number!");
                        break;
                    }
                    if (active.equals("Gym")) gym.switchOffLight(off);
                    else pool.switchOffLight(off);
                    break;

                case "R":
                    if (active.equals("Gym"))
                        System.out.println(gym.reportStatus());
                    else
                        System.out.println(pool.reportStatus());
                    break;

                case "Q":
                    System.out.println(" Exiting program. Goodbye!");
                    input.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
