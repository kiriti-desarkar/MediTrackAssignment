package com.airtribe.meditrack.util;

import java.io.*;

/**
 * Utility class for Java object serialization and deserialization.
 * Demonstrates generic methods and try-with-resources.
 */
public final class SerializationUtil {

    private SerializationUtil() {
        // Utility class - prevent instantiation
    }

    /**
     * Serialize an object to a file
     */
    public static <T> void serialize(T object, String filePath) throws IOException {
        File file = new File(filePath);
        file.getParentFile().mkdirs();

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(object);
        }
    }

    /**
     * Deserialize an object from a file
     */
    @SuppressWarnings("unchecked")
    public static <T> T deserialize(String filePath) throws IOException, ClassNotFoundException {
        File file = new File(filePath);
        if (!file.exists()) {
            return null;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (T) ois.readObject();
        }
    }
}
