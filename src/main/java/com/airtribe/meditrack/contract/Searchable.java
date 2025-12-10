package com.airtribe.meditrack.contract;

import java.util.List;

/**
 * Interface for searchable entities.
 * Demonstrates generic interface with default methods.
 */
public interface Searchable<T> {
    /**
     * Search by name
     */
    List<T> searchByName(String name);

    /**
     * Default method for case-insensitive search
     */
    default List<T> searchByNameIgnoreCase(String name) {
        return searchByName(name.toLowerCase());
    }

    /**
     * Default method to check if any results exist
     */
    default boolean hasResults(String name) {
        return !searchByName(name).isEmpty();
    }
}
