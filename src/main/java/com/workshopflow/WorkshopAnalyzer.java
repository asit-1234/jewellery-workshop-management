package com.workshopflow;

import java.util.List;

public class WorkshopAnalyzer {

    public void displaySummary(List<WorkshopRecord> records) {

        int totalOrders = 0;
        int totalRepairs = 0;
        int completed = 0;
        int urgent = 0;

        for (WorkshopRecord record : records) {

            if (record.getRecordType().equalsIgnoreCase("Order")) {
                totalOrders++;
            }

            if (record.getRecordType().equalsIgnoreCase("Repair")) {
                totalRepairs++;
            }

            if (record.getStatus().equalsIgnoreCase("Completed")) {
                completed++;
            }

            if (record.getPriority().equalsIgnoreCase("Urgent")) {
                urgent++;
            }
        }

        System.out.println("\n========== WORKSHOP SUMMARY ==========");
        System.out.println("Total Records     : " + records.size());
        System.out.println("Total Orders      : " + totalOrders);
        System.out.println("Total Repairs     : " + totalRepairs);
        System.out.println("Completed Records : " + completed);
        System.out.println("Urgent Records    : " + urgent);
        System.out.println("======================================");
    }
}
