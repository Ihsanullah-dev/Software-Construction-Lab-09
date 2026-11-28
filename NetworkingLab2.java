package com.mycompany.lab09.task2;

public class NetworkingLab2 {

    private PrintSpooler spooler;

    // Constructor
    public NetworkingLab2() {

        spooler = PrintSpooler.getInstance();
    }

    // Submit one print job
    public void submitJobs() {

        System.out.println("\nNetworkingLab2 Submitting Job:");

        spooler.addPrintJob(
                "NetworkingLab2",
                "Network_Report.pdf"
        );
    }
}
