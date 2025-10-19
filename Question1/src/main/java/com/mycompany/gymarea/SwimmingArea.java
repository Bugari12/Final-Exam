
package com.mycompany.gymarea;

public class SwimmingArea {
    private int occupants;
    private boolean[] lights = new boolean[3];

    public SwimmingArea() {
        occupants = 0;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public void switchOnLight(int num) {
        if (num >= 1 && num <= 3) {
            lights[num - 1] = true;
        }
    }

    public void switchOffLight(int num) {
        if (num >= 1 && num <= 3) {
            lights[num - 1] = false;
        }
    }

    public String reportStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append("Swimming Area Status:\n");
        sb.append("Occupants: ").append(occupants).append("\n");
        for (int i = 0; i < lights.length; i++) {
            sb.append("Light ").append(i + 1).append(": ").append(lights[i] ? "ON" : "OFF").append("\n");
        }
        return sb.toString();
    }
}
