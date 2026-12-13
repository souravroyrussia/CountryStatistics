package org.example;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;

import java.io.File;
import java.io.IOException;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.LinkedHashMap;

public class Statistics {

    // TASK 1: Internet users percentage by subregion
    public static void showSubregionGraph(List<Country> countries) {

        Map<String, long[]> data = new TreeMap<>();

        for (Country country : countries) {
            String subregion = country.getSubregion();

            data.putIfAbsent(subregion, new long[2]);

            data.get(subregion)[0] += country.getInternetUsers();
            data.get(subregion)[1] += country.getPopulation();
        }

        Map<String, Double> percentages = new LinkedHashMap<>();

        System.out.println("\nINTERNET USERS BY SUBREGION");
        System.out.println("--------------------------------");

        for (Map.Entry<String, long[]> entry : data.entrySet()) {

            long users = entry.getValue()[0];
            long population = entry.getValue()[1];

            double percentage = population > 0
                    ? users * 100.0 / population : 0;

            percentages.put(entry.getKey(), percentage);

            System.out.printf("%s: %.2f%%%n",
                    entry.getKey(), percentage);
        }

        createGraph(percentages);
    }

    // Create a graph and save it as PNG
    private static void createGraph(Map<String, Double> data) {

        int width = 1200;
        int height = Math.max(650, data.size() * 55 + 150);

        BufferedImage image = new BufferedImage(
                width, height, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = image.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, width, height);

        g.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Internet Users Percentage by Subregion",
                300, 45);

        int startY = 100;
        int barHeight = 28;
        int spacing = 48;
        int maxBarWidth = 650;

        for (Map.Entry<String, Double> entry : data.entrySet()) {

            String name = entry.getKey();
            double percentage = entry.getValue();

            int y = startY;
            int barWidth = (int) (percentage / 100.0 * maxBarWidth);

            g.setFont(new Font("Arial", Font.PLAIN, 16));
            g.setColor(Color.BLACK);
            g.drawString(name, 30, y + 21);

            g.setColor(new Color(220, 220, 220));
            g.fillRect(300, y, maxBarWidth, barHeight);

            g.setColor(new Color(40, 120, 200));
            g.fillRect(300, y, barWidth, barHeight);

            g.setColor(Color.BLACK);
            g.drawString(String.format("%.2f%%", percentage),
                    970, y + 21);

            startY += spacing;
        }

        g.dispose();

        try {
            ImageIO.write(image, "png",
                    new File("SubregionStatistics.png"));

            System.out.println(
                    "\nGraph saved: SubregionStatistics.png");

        } catch (IOException e) {
            System.out.println("Could not save graph: "
                    + e.getMessage());
        }
    }

    // TASK 2: Country with minimum internet users in Eastern Europe
    public static void showMinimumEasternEurope(
            List<Country> countries) {

        Country minimum = null;

        for (Country country : countries) {

            if (country.getSubregion() != null
                    && country.getSubregion()
                    .equalsIgnoreCase("Eastern Europe")) {

                if (minimum == null ||
                        country.getInternetUsers()
                                < minimum.getInternetUsers()) {

                    minimum = country;
                }
            }
        }

        System.out.println(
                "\nCOUNTRY WITH MINIMUM INTERNET USERS IN EASTERN EUROPE");

        if (minimum != null) {
            System.out.println("Country: "
                    + minimum.getCountryName());

            System.out.println("Internet users: "
                    + minimum.getInternetUsers());
        } else {
            System.out.println(
                    "No countries found in Eastern Europe.");
        }
    }

    // TASK 3: Countries with 75%-85% internet penetration
    public static void showCountriesBetween75And85(
            List<Country> countries) {

        System.out.println(
                "\nCOUNTRIES WITH 75%-85% INTERNET USERS");

        boolean found = false;

        for (Country country : countries) {

            if (country.getPopulation() <= 0) {
                continue;
            }

            double percentage =
                    country.getInternetUsers() * 100.0
                            / country.getPopulation();

            if (percentage >= 75.0 && percentage <= 85.0) {

                System.out.printf(
                        "%s - %.2f%%%n",
                        country.getCountryName(),
                        percentage);

                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No countries found in this percentage range.");
        }
    }

    // Run all three Variant 10 tasks
    public static void run(List<Country> countries) {

        System.out.println("\n==================================");
        System.out.println("VARIANT 10 - COUNTRY STATISTICS");
        System.out.println("==================================");

        showSubregionGraph(countries);

        showMinimumEasternEurope(countries);

        showCountriesBetween75And85(countries);

        System.out.println(
                "\nALL VARIANT 10 TASKS COMPLETED!");
    }
}
