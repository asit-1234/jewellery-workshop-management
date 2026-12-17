package com.workshopflow;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class DelayRiskAnalyzer {

    public void analyzeRisk(List<WorkshopRecord> records) {

        System.out.println("\n========== SHORT-SCHEDULE RISK ==========");

        int riskCount = 0;

        for (WorkshopRecord record : records) {

            LocalDate received =
                LocalDate.parse(record.getDateReceived());

            LocalDate due =
                LocalDate.parse(record.getDueDate());

            long days = ChronoUnit.DAYS.between(received, due);

            if (days <= 10) {

                riskCount++;

                System.out.println(
                    record.getRecordId()
                    + " | " + record.getRecordType()
                    + " | Scheduled gap: " + days + " days"
                    + " | Priority: " + record.getPriority()
                );
            }
        }

        System.out.println("------------------------------------------");
        System.out.println("Short-Schedule Risk Flags: " + riskCount);
        System.out.println("Note: These are screening flags, not confirmed delays.");
        System.out.println("==========================================");
    }
}