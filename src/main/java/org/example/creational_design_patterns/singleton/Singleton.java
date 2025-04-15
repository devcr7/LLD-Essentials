package org.example.creational_design_patterns.singleton;

public class Singleton {

    // Volatile keyword ensures visibility and ordering
    private static volatile Singleton instance;
    private static int instanceCount = 0;

    // Private constructor prevents instantiation
    private Singleton() {
        instanceCount++;
        System.out.println("Singleton instance no. "+ instanceCount + " created.");
    }

    // Public Strategy to provide access to the instance
    public static Singleton getInstance() {
        if (instance == null) { // First check (no locking)
            synchronized (Singleton.class) {
                if (instance == null) { // Second check (with locking)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}

