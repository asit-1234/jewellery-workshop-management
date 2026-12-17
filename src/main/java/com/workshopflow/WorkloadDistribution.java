package com.workshopflow;

import java.util.List;

public class WorkloadDistribution {

    public void displayDistribution(List<WorkshopRecord> records) {

        int orders = 0;
        int repairs = 0;

        for (WorkshopRecord record : records) {
            if (record.getRecordType().equalsIgnoreCase("Order")) {
                orders++;
            } else if (record.getRecordType().equalsIgnoreCase("Repair")) {
                repairs++;
            }
        }

        System.out.println("\n========== WORKLOAD DISTRIBUTION ==========");
        System.out.println("Orders  : " + orders);
        System.out.println("Repairs : " + repairs);

        if (!records.isEmpty()) {
            System.out.printf("Order Share  : %.2f%%%n",
                    orders * 100.0 / records.size());

            System.out.printf("Repair Share : %.2f%%%n",
                    repairs * 100.0 / records.size());
        }

        System.out.println("===========================================");
    }
}
