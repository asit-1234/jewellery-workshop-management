package com.workshopflow;

import java.util.List;

public class WorkshopFlowApplication {

    public static void main(String[] args) {

        System.out.println("\n==================================");
        System.out.println("       WELCOME TO WORKSHOPFLOW");
        System.out.println("==================================");

        CSVReader reader = new CSVReader();

        List<WorkshopRecord> records =
                reader.readRecords("workshopflow_dataset.csv");

        if (records.isEmpty()) {
            System.out.println("No valid records available.");
            return;
        }

        WorkshopAnalyzer analyzer = new WorkshopAnalyzer();
        analyzer.displaySummary(records);

        WorkloadAnalyzer workload = new WorkloadAnalyzer();
        workload.analyzeWorkload(records);

        PriorityAnalyzer priority = new PriorityAnalyzer();
        priority.displayUrgentRecords(records);

        DelayRiskAnalyzer risk = new DelayRiskAnalyzer();
        risk.analyzeRisk(records);

        WorkloadDistribution distribution =
                new WorkloadDistribution();
        distribution.displayDistribution(records);

        DailyWorkshopReport report =
                new DailyWorkshopReport();
        report.generateReport(records);

        RecordSearch search = new RecordSearch();
        search.searchById(records, "R002");

        System.out.println("\nWorkshopFlow completed successfully.");
    }
}