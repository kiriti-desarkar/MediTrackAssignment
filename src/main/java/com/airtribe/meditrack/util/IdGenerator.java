package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Singleton pattern demonstration for ID generation.
 * Uses eager initialization (instance created at class loading).
 * Demonstrates static blocks, AtomicInteger for thread-safety.
 */
public final class IdGenerator {
    // Eager Singleton - instance created at class loading time
    private static final IdGenerator INSTANCE = new IdGenerator();

    private static final AtomicInteger COUNTER = new AtomicInteger(1000);

    static {
        // Static block to demonstrate initialization
        // Could load last used id from disk in a real app
        System.out.println("[IdGenerator] Static block initialized with start=" + COUNTER.get());
    }

    /**
     * Private constructor prevents instantiation from outside
     */
    private IdGenerator() {
        System.out.println("[IdGenerator] Singleton instance created (eager initialization)");
    }

    /**
     * Get the singleton instance (eager initialization)
     */
    public static IdGenerator getInstance() {
        return INSTANCE;
    }

    /**
     * Generate next ID with given prefix
     */
    public static String nextId(String prefix) {
        return prefix + COUNTER.getAndIncrement();
    }

    /**
     * Get current counter value (for testing/debugging)
     */
    public int getCurrentCounter() {
        return COUNTER.get();
    }
}
