package com.mycompany.lab09.task1;

public class DatabaseConnectionManager {

    // Static Singleton instance
    private static DatabaseConnectionManager instance;

    // Constructor counter
    private static int constructorCount = 0;

    // Private constructor
    private DatabaseConnectionManager() {

        constructorCount++;

        System.out.println("Database Connection Created!");
    }

    // Lazy Singleton method
    public static DatabaseConnectionManager getInstance() {

        if (instance == null) {

            instance = new DatabaseConnectionManager();
        }

        return instance;
    }

    // Execute query method
    public void executeQuery(String moduleName, String sql) {

        System.out.println("\nModule Name: " + moduleName);

        System.out.println("Executing Query: " + sql);

        System.out.println("Query Executed Successfully!");
    }

    // Return constructor count
    public static int getConstructorCount() {

        return constructorCount;
    }
}
