
package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        try {
            // Step 1: Read CSV data
            List<Country> countries =
                    CsvReader.readCountries("data/Country.csv");
            Statistics.run(countries);

            System.out.println("CSV DATA LOADED: " +
                    countries.size() + " countries");

            // Step 2: Create SQLite tables
            Database.createTables();

            System.out.println("Database tables created.");

            // Step 3: Save countries into database
            Database.saveCountries(countries);

            System.out.println("All countries saved successfully.");

            // Step 4: Display total countries
            try (Connection connection = Database.connect()) {

                String sql = """
                        SELECT COUNT(*) AS total
                        FROM countries
                        """;

                try (PreparedStatement ps =
                             connection.prepareStatement(sql);
                     ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        System.out.println(
                                "\nTOTAL COUNTRIES IN DATABASE: "
                                        + rs.getInt("total"));
                    }
                }

                // Step 5: Display top 10 countries by population
                String topCountries = """
                        SELECT c.name, s.population, s.internet_users
                        FROM countries c
                        JOIN country_statistics s
                        ON c.id = s.country_id
                        ORDER BY s.population DESC
                        LIMIT 10
                        """;

                System.out.println("\nTOP 10 COUNTRIES BY POPULATION");
                System.out.println("--------------------------------");

                try (PreparedStatement ps =
                             connection.prepareStatement(topCountries);
                     ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        System.out.printf(
                                "%-25s Population: %,d | Internet users: %,d%n",
                                rs.getString("name"),
                                rs.getLong("population"),
                                rs.getLong("internet_users")
                        );
                    }
                }
            }

            System.out.println("\nPROJECT EXECUTED SUCCESSFULLY!");

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
