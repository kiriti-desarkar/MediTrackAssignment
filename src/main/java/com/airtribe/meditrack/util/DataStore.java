package com.airtribe.meditrack.util;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class DataStore<T> {
    private final Map<String, T> map = new ConcurrentHashMap<>();

    public void save(String id, T entity) {
        map.put(id, entity);
    }

    public Optional<T> findById(String id) {
        return Optional.ofNullable(map.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(map.values());
    }

    public void delete(String id) {
        map.remove(id);
    }

    public boolean exists(String id) {
        return map.containsKey(id);
    }
}

