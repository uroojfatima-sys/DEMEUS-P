package com.demeus.repository;

import static org.junit.jupiter.api.Assertions.*;
import com.demeus.model.*;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class JsonRepositoryIntegrationTest {
    @TempDir Path temporaryDirectory;
    @Test void artifactSurvivesRepositoryReopen() {
        Path file = temporaryDirectory.resolve("artifacts.json");
        JsonArtifactRepository first = new JsonArtifactRepository(file);
        first.save(new BasicArtifact("A-10", "Terracotta Horse", ArtifactCategory.SCULPTURE,
                "Taxila", "Gandhara", 300, "", Condition.MINOR_DAMAGE));
        JsonArtifactRepository reopened = new JsonArtifactRepository(file);
        assertEquals("Terracotta Horse", reopened.findById("A-10").orElseThrow().getTitle());
        assertEquals(Condition.MINOR_DAMAGE, reopened.findById("A-10").orElseThrow().getCondition());
    }
    @Test void exhibitionSurvivesRepositoryReopen() {
        Path file = temporaryDirectory.resolve("exhibitions.json");
        Exhibition first = new Exhibition("EX-1", "Indus Gallery", "Ancient", "Test");
        first.addArtifact("A-1");
        new JsonExhibitionRepository(file).save(first);
        Exhibition loaded = new JsonExhibitionRepository(file).findById("EX-1").orElseThrow();
        assertEquals("Indus Gallery", loaded.getName());
        assertTrue(loaded.getArtifactIds().contains("A-1"));
    }
}
