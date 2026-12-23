package org.example.logging;

import java.util.ArrayList;
import java.util.List;

/**
 * <b>Singleton</b> pattern.
 *
 * <p>A single, globally-shared audit log that records every operation the
 * system performs. There must be exactly one shared log so that no matter which
 * service (math / text / collection) or which decorator writes to it, all
 * entries are collected in one place.
 *
 * <p><b>Problem it solves:</b> before this, there was no central place to see
 * what the library actually did at runtime. Creating a new logger object in
 * each class would scatter the history across many unrelated instances. The
 * Singleton guarantees one shared instance with a single global access point
 * ({@link #getInstance()}), while the private constructor prevents anyone from
 * creating additional instances.
 *
 * <p>The instance is created eagerly in a {@code static final} field, so it is
 * initialized by the class loader in a thread-safe way. The mutating methods are
 * {@code synchronized} to stay safe if several threads log at once.
 */
public final class OperationLogger {

    /** The single, eagerly-created instance (thread-safe via the class loader). */
    private static final OperationLogger INSTANCE = new OperationLogger();

    /** The recorded log entries, in the order they occurred. */
    private final List<String> entries = new ArrayList<>();

    /** Private constructor: no one outside can create another instance. */
    private OperationLogger() {
    }

    /**
     * Returns the single shared logger instance.
     *
     * @return the one and only {@code OperationLogger}
     */
    public static OperationLogger getInstance() {
        return INSTANCE;
    }

    /**
     * Records a single operation entry.
     *
     * @param entry a human-readable description of the operation performed
     */
    public synchronized void log(String entry) {
        entries.add(entry);
    }

    /**
     * Returns a copy of all recorded entries (defensive copy, so callers cannot
     * modify the internal log).
     *
     * @return the list of log entries in chronological order
     */
    public synchronized List<String> getEntries() {
        return new ArrayList<>(entries);
    }

    /**
     * Returns how many operations have been logged so far.
     *
     * @return the number of log entries
     */
    public synchronized int count() {
        return entries.size();
    }

    /** Clears the log (useful for tests or between runs). */
    public synchronized void clear() {
        entries.clear();
    }
}
