package com.lpu.onlinetesttt;

import java.io.File;
import java.util.Scanner;

public class LogProcessor implements Runnable {

    private String filePath;
    private ActivityAggregator aggregator;

    public LogProcessor(String filePath, ActivityAggregator aggregator) {
        this.filePath = filePath;
        this.aggregator = aggregator;
    }

    public void run() {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                String[] parts = line.split(" ");

                if (parts.length != 3) continue;

                LogEntry entry = new LogEntry(parts[0], parts[1], parts[2]);

                aggregator.addActivity(entry.getUserId());
            }

        } catch (Exception e) {
            System.out.println("Error reading file: " + filePath);
        }
    }
}
