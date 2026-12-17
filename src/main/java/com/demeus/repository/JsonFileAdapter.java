package com.demeus.repository;

import com.demeus.exception.DataStorageException;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Adapter that isolates JSON serialization and local file access. */
public class JsonFileAdapter {
    private static final Logger LOGGER = Logger.getLogger(JsonFileAdapter.class.getName());
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public <T> T read(Path path, Type type, T fallback) {
        try {
            if (Files.notExists(path)) return fallback;
            String json = Files.readString(path);
            T value = gson.fromJson(json, type);
            return value == null ? fallback : value;
        } catch (IOException | RuntimeException exception) {
            if (exception instanceof DataStorageException storageException) throw storageException;
            LOGGER.log(Level.SEVERE, "Failed to read museum data from " + path, exception);
            throw new DataStorageException("Could not read data file: " + path, exception);
        }
    }

    public void write(Path path, Object value) {
        try {
            Path parent = path.toAbsolutePath().getParent();
            if (parent != null) Files.createDirectories(parent);
            Files.writeString(path, gson.toJson(value), StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
        } catch (IOException | RuntimeException exception) {
            if (exception instanceof DataStorageException storageException) throw storageException;
            LOGGER.log(Level.SEVERE, "Failed to save museum data to " + path, exception);
            throw new DataStorageException("Could not save data file: " + path, exception);
        }
    }
}
