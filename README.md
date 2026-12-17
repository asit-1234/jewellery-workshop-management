WorkshopFlow

Workload and Commitment Assistant for an Independent Goldsmith

1. About the Project

WorkshopFlow is a Java-based application designed around the record-management and workload-tracking needs of a small, independently operated jewellery workshop.

It reads workshop records from a CSV file and presents a dashboard with order and repair summaries, priority information, schedule-gap analysis and record search.

2. Problem Observed

The workshop is managed by one goldsmith who handles multiple orders and customer-related tasks. Records are maintained manually in notebooks and bills.

WorkshopFlow explores how a simple software tool can make these records easier to review and analyse.

3. Main Features

- Reads workshop records from a CSV file.
- Displays total orders and repairs.
- Shows completed and urgent record counts.
- Provides workload distribution.
- Identifies short scheduled gaps for review.
- Allows searching records by ID.
- Displays workshop summaries.

4. Technologies Used

- Java
- HTML
- CSS
- JavaScript
- CSV
- JDK built-in HTTP server

5. Project Structure

jewellery-workshop-management/
├── src/
│   └── main/
│       ├── java/com/workshopflow/
│       └── resources/static/
├── out/
├── workshopflow_dataset.csv
├── research.md
├── fieldwork.md
└── README.md

6. How to Run

Requirements: Java JDK installed.

Open PowerShell in the project folder and run:

javac -d out src\main\java\com\workshopflow\*.java

Then start the application:

java -cp out com.workshopflow.WorkshopFlowServer

Open this address in your browser:

http://localhost:8080

7. Sample Output

The current dataset produces:

- Total records: 20
- Orders: 18
- Repairs: 2
- Completed records: 20
- Urgent records: 7

These figures describe the current CSV file, not the workshop's live workload.

8. Data and Limitations

The application uses "workshopflow_dataset.csv", prepared from workshop records.

Some fields and entries require further verification against the original notebook. Therefore, the current output should be treated as a demonstration and historical analysis, not as verified live workshop data.

Short-schedule flags are screening indicators and do not prove that an order was delayed.

9. Future Improvements

- Workload-aware task prioritisation.
- Better delivery commitment tracking.
- Customer payment-history management.
- Delay-risk analysis using verified records.
- Support for additional workshop records.

10. Fieldwork and Research

Refer to:

- "research.md"
- "fieldwork.md"

The project was developed around an observed independent jewellery workshop.

Workshop location: [Nerul,Navi Mumbai,Maharashtra]
Observation date: [12 December 2026]

11. Demonstration

Screen recording: ## Project Demo

[Watch the WorkshopFlow Demo](WorkshopFlow_Demo.mp4)

---

Developed as a practical software project using Java and web technologies.
