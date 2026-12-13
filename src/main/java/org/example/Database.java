
package org.example;

import java.sql.*;
import java.util.List;

public class Database {

    private static final String URL =
            "jdbc:sqlite:country_statistics.db";

    // Connect to SQLite
    public static Connection connect() throws SQLException {

        Connection connection = DriverManager.getConnection(URL);

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        return connection;
    }

    // Create database tables (3NF)
    public static void createTables() throws SQLException {

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS regions (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL UNIQUE
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS subregions (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL,
                        region_id INTEGER NOT NULL,
                        UNIQUE(name, region_id),
                        FOREIGN KEY(region_id) REFERENCES regions(id)
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS countries (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL UNIQUE,
                        subregion_id INTEGER NOT NULL,
                        FOREIGN KEY(subregion_id) REFERENCES subregions(id)
                    )
                    """);

            statement.execute("""
                    CREATE TABLE IF NOT EXISTS country_statistics (
                        country_id INTEGER PRIMARY KEY,
                        internet_users INTEGER NOT NULL,
                        population INTEGER NOT NULL,
                        FOREIGN KEY(country_id) REFERENCES countries(id)
                    )
                    """);
        }
    }

    // Save CSV data into SQLite
    public static void saveCountries(List<Country> list)
            throws SQLException {

        try (Connection connection = connect()) {

            connection.setAutoCommit(false);

            try {

                for (Country country : list) {

                    // Insert region
                    int regionId = insertAndGetId(
                            connection,
                            "INSERT OR IGNORE INTO regions(name) VALUES(?)",
                            new Object[]{country.getRegion()},
                            "SELECT id FROM regions WHERE name = ?",
                            new Object[]{country.getRegion()}
                    );

                    // Insert subregion
                    int subregionId = insertAndGetId(
                            connection,
                            """
                            INSERT OR IGNORE INTO subregions(name, region_id)
                            VALUES(?, ?)
                            """,
                            new Object[]{
                                    country.getSubregion(),
                                    regionId
                            },
                            """
                            SELECT id FROM subregions
                            WHERE name = ? AND region_id = ?
                            """,
                            new Object[]{
                                    country.getSubregion(),
                                    regionId
                            }
                    );

                    // Insert country
                    int countryId = insertAndGetId(
                            connection,
                            """
                            INSERT OR IGNORE INTO countries(name, subregion_id)
                            VALUES(?, ?)
                            """,
                            new Object[]{
                                    country.getCountryName(),
                                    subregionId
                            },
                            "SELECT id FROM countries WHERE name = ?",
                            new Object[]{
                                    country.getCountryName()
                            }
                    );

                    // Insert statistics
                    try (PreparedStatement ps =
                                 connection.prepareStatement("""
                            INSERT OR REPLACE INTO country_statistics
                            (country_id, internet_users, population)
                            VALUES (?, ?, ?)
                            """)) {

                        ps.setInt(1, countryId);
                        ps.setLong(2, country.getInternetUsers());
                        ps.setLong(3, country.getPopulation());

                        ps.executeUpdate();
                    }
                }

                connection.commit();

            } catch (SQLException e) {

                connection.rollback();
                throw e;
            }
        }
    }

    // Insert data and retrieve its database ID
    private static int insertAndGetId(
            Connection connection,
            String insertSql,
            Object[] insertValues,
            String selectSql,
            Object[] selectValues
    ) throws SQLException {

        try (PreparedStatement ps =
                     connection.prepareStatement(insertSql)) {

            for (int i = 0; i < insertValues.length; i++) {
                ps.setObject(i + 1, insertValues[i]);
            }

            ps.executeUpdate();
        }

        try (PreparedStatement ps =
                     connection.prepareStatement(selectSql)) {

            for (int i = 0; i < selectValues.length; i++) {
                ps.setObject(i + 1, selectValues[i]);
            }

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }

        throw new SQLException(
                "Could not retrieve database ID"
        );
    }
}
