package com.mycompany.lab09.task2;

public class SoftwareLab1 {

    private PrintSpooler spooler;

    // Constructor
    public SoftwareLab1() {

        spooler = PrintSpooler.getInstance();
    }

    // Submit two print jobs
    public void submitJobs() {

        System.out.println("\nSoftwareLab1 Submitting Jobs:");

        spooler.addPrintJob(
                "SoftwareLab1",
                "Software_Construction.pdf"
        );

        spooler.addPrintJob(
                "SoftwareLab1",
                "Java_Assignment.docx"
        );
    }
}
