package com.workshopflow;

import java.util.List;

public class PriorityAnalyzer {

    public void displayUrgentRecords(List<WorkshopRecord> records) {

        System.out.println("\n========== PRIORITY INSIGHTS ==========");

        int count = 0;

        for (WorkshopRecord record : records) {

            if (record.getPriority().equalsIgnoreCase("Urgent")) {

                count++;

                System.out.println(
                    record.getRecordId()
                    + " | " + record.getRecordType()
                    + " | Received: " + record.getDateReceived()
                    + " | Due: " + record.getDueDate()
                );
            }
        }

        System.out.println("---------------------------------------");
        System.out.println("Total Urgent Records: " + count);
        System.out.println("=======================================");
    }
}