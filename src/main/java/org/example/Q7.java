package org.example;

public class Q7 {
    class EarthVolume {
    public static void main(String[] args) {
        double radius = 6378;
        double volumeKm = (4.0/3) * Math.PI * Math.pow(radius, 3);

        double volumeMiles = volumeKm / Math.pow(1.6, 3);

        System.out.println("Volume in km^3 = " + volumeKm +
                "\nVolume in miles^3 = " + volumeMiles);
    }
}
}
