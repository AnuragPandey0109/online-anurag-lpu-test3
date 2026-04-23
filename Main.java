package com.lpu.onlinetesttt;

import java.io.File;

public class Main {
    public static void main(String[] args) {

        File folder = new File("logs");
        File[] files = folder.listFiles();

        ActivityAggregator aggregator = new ActivityAggregator();

        if (files == null || files.length == 0) {
            System.out.println("No files found");
            return;
        }

        Thread[] threads = new Thread[files.length];
        int count = 0;

        for (File file : files) {
            if (file.isFile()) {
                LogProcessor processor = new LogProcessor(file.getPath(), aggregator);
                threads[count] = new Thread(processor);
                threads[count].start();
                count++;
            }
        }

        for (int i = 0; i < count; i++) {
            try {
                threads[i].join();
            } catch (Exception e) {
                System.out.println("Thread interrupted");
            }
        }

        ReportGenerator.generate(aggregator);

        System.out.println("Report generated!");
    }
}
