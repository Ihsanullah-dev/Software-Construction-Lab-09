package com.mycompany.lab09.task2;

import java.util.LinkedList;
import java.util.Queue;

public class PrintSpooler {

    // Singleton instance
    private static PrintSpooler instance;

    // Shared print queue
    private Queue<String> printQueue;

    // Private constructor
    private PrintSpooler() {

        printQueue = new LinkedList<>();

        System.out.println("Print Spooler Created!");
    }

    // Singleton method
    public static synchronized PrintSpooler getInstance() {

        if (instance == null) {

            instance = new PrintSpooler();
        }

        return instance;
    }

    // Add print job
    public synchronized void addPrintJob(
            String labName, String documentName) {

        String job = labName + " - " + documentName;

        printQueue.add(job);

        System.out.println("Print Job Added: " + job);
    }

    // Process next job
    public synchronized void processNextJob() {

        if (!printQueue.isEmpty()) {

            String job = printQueue.poll();

            System.out.println("Processing Job: " + job);

        } else {

            System.out.println("No Pending Print Jobs!");
        }
    }

    // Get pending job count
    public synchronized int getPendingJobCount() {

        return printQueue.size();
    }
}
