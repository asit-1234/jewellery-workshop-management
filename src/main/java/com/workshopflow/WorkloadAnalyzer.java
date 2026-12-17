package com.workshopflow;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class WorkloadAnalyzer {

    public void analyzeWorkload(List<WorkshopRecord> records) {

        long totalDays = 0;
        int validRecords = 0;
        long shortest = Long.MAX_VALUE;
        long longest = Long.MIN_VALUE;

        for (WorkshopRecord record : records) {

            try {
                LocalDate received = LocalDate.parse(
                    record.getDateReceived()
                );

                LocalDate due = LocalDate.parse(
                    record.getDueDate()
                );

                long days = ChronoUnit.DAYS.between(received, due);

                totalDays += days;
                validRecords++;

                shortest = Math.min(shortest, days);
                longest = Math.max(longest, days);

            } catch (Exception e) {
                System.out.println(
                    "Invalid date in record: " + record.getRecordId()
                );
            }
        }

        System.out.println("\n========== WORKLOAD ANALYSIS ==========");

        if (validRecords > 0) {
            System.out.println("Records Analyzed       : " + validRecords);
            System.out.println("Total Scheduled Days   : " + totalDays);
            System.out.println("Shortest Scheduled Gap : " + shortest);
            System.out.println("Longest Scheduled Gap  : " + longest);

            double average = (double) totalDays / validRecords;

            System.out.printf(
                "Average Scheduled Gap  : %.2f days%n", average
            );
        }

        System.out.println("=======================================");
    }
}
