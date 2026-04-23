package com.lpu.onlinetesttt;

import java.io.FileWriter;
import java.util.Map;

public class ReportGenerator {

    public static void generate(ActivityAggregator aggregator) {
        try {
            FileWriter writer = new FileWriter("report.txt");

            writer.write("USER ACTIVITY REPORT");

            for (Map.Entry<String, Integer> entry : aggregator.getData().entrySet()) {
                writer.write(entry.getKey() + ": " + entry.getValue() + " actions\n");
            }

        } catch (Exception e) {
            System.out.println("Error writing report");
        }
    }
}
