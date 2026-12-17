package com.workshopflow;

import java.util.List;

public class RecordSearch {

    public void searchById(List<WorkshopRecord> records, String id) {

        boolean found = false;

        for (WorkshopRecord record : records) {

            if (record.getRecordId().equalsIgnoreCase(id)) {

                System.out.println("\n========== RECORD DETAILS ==========");
                System.out.println("Record ID     : " + record.getRecordId());
                System.out.println("Record Type   : " + record.getRecordType());
                System.out.println("Date Received : " + record.getDateReceived());
                System.out.println("Due Date      : " + record.getDueDate());
                System.out.println("Status        : " + record.getStatus());
                System.out.println("Priority      : " + record.getPriority());
                System.out.println("====================================");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Record not found: " + id);
        }
    }
}
