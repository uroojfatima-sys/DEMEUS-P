package com.demeus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import com.demeus.model.Artifact;
import com.demeus.model.ArtifactCategory;
import com.demeus.model.BasicArtifact;
import com.demeus.model.Condition;
import com.demeus.model.Exhibition;
import com.demeus.repository.ArtifactRepository;
import com.demeus.repository.ExhibitionRepository;
import java.util.List;
import org.junit.jupiter.api.Test;

class ReportServiceTest {
    @Test void summarizesCollectionAndFlagsHighPriorityArtifacts() {
        ArtifactRepository artifacts = mock(ArtifactRepository.class);
        ExhibitionRepository exhibitions = mock(ExhibitionRepository.class);
        Artifact damaged = new BasicArtifact("A-1", "Damaged Bowl", ArtifactCategory.POTTERY,
                "Sindh", "Ancient", 1200, "", Condition.DAMAGED);
        Artifact stable = new BasicArtifact("A-2", "Stable Coin", ArtifactCategory.COIN,
                "Punjab", "Mughal", 1700, "", Condition.GOOD_STABLE);
        when(artifacts.findAll()).thenReturn(List.of(damaged, stable));
        when(exhibitions.findAll()).thenReturn(List.of(new Exhibition("EX-1", "Gallery", "History", "")));
        ReportService reports = new ReportService(artifacts, exhibitions, new PreservationService());
        assertEquals(2, reports.total());
        assertEquals(1, reports.exhibitionsCount());
        assertEquals(1, reports.byCategory().get("Pottery"));
        assertEquals(1, reports.byCondition().get("Good Stable"));
        assertEquals(1, reports.byPriority().get("High"));
        assertEquals(List.of(damaged), reports.attention());
        assertTrue(reports.byPriority().containsKey("Low"));
    }
}
