package com.workshopflow;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {

    public List<WorkshopRecord> readRecords(String filePath) {

        List<WorkshopRecord> records = new ArrayList<>();

        int invalidRows = 0;

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] values = line.split(",", -1);

                try {

                    if (values.length != 6) {
                        throw new IllegalArgumentException("Incorrect columns");
                    }

                    for (String value : values) {
                        if (value.trim().isEmpty()) {
                            throw new IllegalArgumentException("Empty field");
                        }
                    }

                    String type = values[1].trim();

                    if (!type.equalsIgnoreCase("Order")
                            && !type.equalsIgnoreCase("Repair")) {
                        throw new IllegalArgumentException("Invalid record type");
                    }

                    LocalDate received =
                            LocalDate.parse(values[2].trim());

                    LocalDate due =
                            LocalDate.parse(values[3].trim());

                    if (due.isBefore(received)) {
                        throw new IllegalArgumentException("Invalid date order");
                    }

                    WorkshopRecord record = new WorkshopRecord(
                            values[0].trim(),
                            type,
                            values[2].trim(),
                            values[3].trim(),
                            values[4].trim(),
                            values[5].trim()
                    );

                    records.add(record);

                } catch (Exception e) {
                    invalidRows++;
                    System.out.println("Invalid CSV row: " + line);
                    System.out.println("Reason: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            System.out.println("CSV reading error: " + e.getMessage());
        }

        System.out.println("\nCSV VALIDATION");
        System.out.println("Valid records   : " + records.size());
        System.out.println("Invalid records : " + invalidRows);

        return records;
    }
}