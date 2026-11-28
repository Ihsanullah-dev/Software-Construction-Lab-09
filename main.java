package com.mycompany.lab09.task3;

public class main {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" NAIVE SINGLETON");
        System.out.println("================================");

        // Create five threads
        Thread[] threads = new Thread[5];

        for (int i = 0; i < 5; i++) {

            threads[i] = new Thread(() -> {

                AuditLogger logger = AuditLogger.getInstance();

                System.out.println(
                        Thread.currentThread().getName()
                        + " Identity HashCode: "
                        + System.identityHashCode(logger)
                );

            }, "Thread-" + (i + 1));

            // Start thread
            threads[i].start();
        }

        // Wait for all threads
        for (Thread thread : threads) {

            try {

                thread.join();

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\nNaive Singleton Test Completed!");
    }
}
