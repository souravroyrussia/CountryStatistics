
package org.example;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvReader {

    public static List<Country> readCountries(String fileName)
            throws IOException {

        List<Country> countries = new ArrayList<>();

        InputStream input = CsvReader.class
                .getClassLoader()
                .getResourceAsStream(fileName);

        if (input == null) {
            throw new IOException("CSV file not found: " + fileName);
        }

        try (InputStreamReader reader =
                     new InputStreamReader(input, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setTrim(true)
                     .get()
                     .parse(reader)) {

            for (CSVRecord record : parser) {

                String countryName = record.get("Country or area");
                String subregion = record.get("Subregion");
                String region = record.get("Region");

                Long internetUsers = parseNumber(
                        record.get("Internet users")
                );

                Long population = parseNumber(
                        record.get("Population")
                );

                Country country = new Country(
                        countryName,
                        subregion,
                        region,
                        internetUsers,
                        population
                );

                countries.add(country);
            }
        }

        return countries;
    }

    private static Long parseNumber(String value) {

        if (value == null || value.trim().isEmpty()) {
            return 0L;
        }

        return Long.parseLong(
                value.replace(",", "").trim()
        );
    }
}
