package com.demeus.repository;

import static org.junit.jupiter.api.Assertions.*;
import com.demeus.exception.DataStorageException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class JsonFileAdapterTest {
    @TempDir Path temporaryDirectory;
    @Test void missingFileReturnsFallback() {
        assertEquals(List.of(), new JsonFileAdapter().read(temporaryDirectory.resolve("missing.json"),
                new com.google.gson.reflect.TypeToken<List<String>>() { }.getType(), List.of()));
    }
    @Test void malformedJsonIsReportedAsStorageFailure() throws Exception {
        Path file = temporaryDirectory.resolve("bad.json");
        java.nio.file.Files.writeString(file, "{not-json");
        assertThrows(DataStorageException.class, () -> new JsonFileAdapter().read(file,
                new com.google.gson.reflect.TypeToken<List<String>>() { }.getType(), List.of()));
    }
}
