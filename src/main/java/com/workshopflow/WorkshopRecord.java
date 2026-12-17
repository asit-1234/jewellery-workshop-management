package com.workshopflow;

public class WorkshopRecord {

    private String recordId;
    private String recordType;
    private String dateReceived;
    private String dueDate;
    private String status;
    private String priority;

    public WorkshopRecord(String recordId, String recordType,
                          String dateReceived, String dueDate,
                          String status, String priority) {

        this.recordId = recordId;
        this.recordType = recordType;
        this.dateReceived = dateReceived;
        this.dueDate = dueDate;
        this.status = status;
        this.priority = priority;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getRecordType() {
        return recordType;
    }

    public String getDateReceived() {
        return dateReceived;
    }

    public String getDueDate() {
        return dueDate;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }
}