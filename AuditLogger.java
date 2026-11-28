package com.mycompany.lab09.task3;

public class AuditLogger {

    // Volatile Singleton instance
    private static volatile AuditLogger instance;

    // Private constructor
    private AuditLogger() {

        System.out.println("AuditLogger Object Created!");
    }

    // Thread-safe Double-Checked Locking
    public static AuditLogger getInstance() {

        if (instance == null) {

            synchronized (AuditLogger.class) {

                if (instance == null) {

                    instance = new AuditLogger();
                }
            }
        }

        return instance;
    }
}
