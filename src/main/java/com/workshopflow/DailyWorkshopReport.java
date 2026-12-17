package com.workshopflow;

import java.util.List;

public class DailyWorkshopReport {

    public void generateReport(List<WorkshopRecord> records) {

        int orders = 0;
        int repairs = 0;
        int urgent = 0;
        int completed = 0;

        for (WorkshopRecord record : records) {

            if (record.getRecordType().equalsIgnoreCase("Order")) {
                orders++;
            }

            if (record.getRecordType().equalsIgnoreCase("Repair")) {
                repairs++;
            }

            if (record.getPriority().equalsIgnoreCase("Urgent")) {
                urgent++;
            }

            if (record.getStatus().equalsIgnoreCase("Completed")) {
                completed++;
            }
        }

        System.out.println("\n========== WORKSHOP REPORT ==========");
        System.out.println("Total Records     : " + records.size());
        System.out.println("Total Orders      : " + orders);
        System.out.println("Total Repairs     : " + repairs);
        System.out.println("Completed Records : " + completed);
        System.out.println("Urgent Records    : " + urgent);
        System.out.println("=====================================");
    }
}
