package com.workshopflow;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class WorkshopFlowServer {

    private static final String CSV_FILE = "workshopflow_dataset.csv";

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        server.createContext("/", exchange -> {
            String path = exchange.getRequestURI().getPath();

            if (path.equals("/api/records")) {
                send(exchange, getRecordsJson(), "application/json");
            } else if (path.equals("/api/summary")) {
                send(exchange, getSummaryJson(), "application/json");
            } else {
                sendFile(exchange, path);
            }
        });

        server.start();

        System.out.println("WorkshopFlow server started!");
        System.out.println("Open: http://localhost:8080");
    }

    private static void sendFile(HttpExchange exchange, String path)
            throws IOException {

        if (path.equals("/")) {
            path = "/index.html";
        }

        Path file = Paths.get(
                "src/main/resources/static" + path).normalize();

        Path root = Paths.get(
                "src/main/resources/static").toAbsolutePath().normalize();

        if (!file.toAbsolutePath().normalize().startsWith(root)
                || !Files.exists(file)
                || Files.isDirectory(file)) {
            send(exchange, "File not found", "text/plain");
            return;
        }

        String type = "text/plain";

        if (path.endsWith(".html")) type = "text/html";
        else if (path.endsWith(".css")) type = "text/css";
        else if (path.endsWith(".js")) type = "application/javascript";

        send(exchange,
                Files.readString(file, StandardCharsets.UTF_8),
                type);
    }

    private static List<String[]> readRecords() throws IOException {

        List<String[]> records = new ArrayList<>();

        try (BufferedReader reader =
                     Files.newBufferedReader(Paths.get(CSV_FILE))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",", -1);

                if (values.length == 6) {
                    records.add(values);
                }
            }
        }

        return records;
    }

    private static String getRecordsJson() throws IOException {

        List<String[]> records = readRecords();
        StringBuilder json = new StringBuilder("[");

        for (int i = 0; i < records.size(); i++) {
            String[] r = records.get(i);

            if (i > 0) json.append(",");

            json.append("{")
                    .append("\"recordId\":\"").append(escape(r[0])).append("\",")
                    .append("\"recordType\":\"").append(escape(r[1])).append("\",")
                    .append("\"dateReceived\":\"").append(escape(r[2])).append("\",")
                    .append("\"dueDate\":\"").append(escape(r[3])).append("\",")
                    .append("\"status\":\"").append(escape(r[4])).append("\",")
                    .append("\"priority\":\"").append(escape(r[5])).append("\"")
                    .append("}");
        }

        return json.append("]").toString();
    }

    private static String getSummaryJson() throws IOException {

        List<String[]> records = readRecords();

        int total = records.size();
        int orders = 0, repairs = 0, urgent = 0, risk = 0;
        long totalDays = 0;
        long shortest = Long.MAX_VALUE;

        for (String[] r : records) {
            if (r[1].equalsIgnoreCase("Order")) orders++;
            if (r[1].equalsIgnoreCase("Repair")) repairs++;
            if (r[5].equalsIgnoreCase("Urgent")) urgent++;

            try {
                long days = java.time.temporal.ChronoUnit.DAYS.between(
                        java.time.LocalDate.parse(r[2]),
                        java.time.LocalDate.parse(r[3]));

                totalDays += days;
                shortest = Math.min(shortest, days);

                if (days <= 10) risk++;

            } catch (Exception ignored) {
            }
        }

        double average = total == 0 ? 0 : (double) totalDays / total;
        long shortestGap = total == 0 ? 0 : shortest;

        double orderPercentage =
                total == 0 ? 0 : orders * 100.0 / total;

        double repairPercentage =
                total == 0 ? 0 : repairs * 100.0 / total;

        return "{"
                + "\"totalRecords\":" + total + ","
                + "\"totalOrders\":" + orders + ","
                + "\"totalRepairs\":" + repairs + ","
                + "\"urgentRecords\":" + urgent + ","
                + "\"averageGap\":" + String.format(Locale.US, "%.2f", average) + ","
                + "\"shortestGap\":" + shortestGap + ","
                + "\"riskFlags\":" + risk + ","
                + "\"orderPercentage\":" + String.format(Locale.US, "%.2f", orderPercentage) + ","
                + "\"repairPercentage\":" + String.format(Locale.US, "%.2f", repairPercentage)
                + "}";
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    private static void send(HttpExchange exchange,
                             String response,
                             String contentType) throws IOException {

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type", contentType + "; charset=UTF-8");

        exchange.getResponseHeaders().set(
                "X-Content-Type-Options", "nosniff");

        exchange.sendResponseHeaders(200, bytes.length);

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }
}
