package com.demeus.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import com.demeus.model.*;
import com.demeus.repository.*;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class ExhibitionServiceTest {
    @Test void createsAndAssignsThenRemovesArtifact() {
        ExhibitionRepository exhibitions = mock(ExhibitionRepository.class);
        ArtifactRepository artifacts = mock(ArtifactRepository.class);
        Artifact artifact = new BasicArtifact("A-1", "Bowl", ArtifactCategory.POTTERY,
                "Sindh", "Ancient", 1000, "", Condition.GOOD_STABLE);
        Exhibition exhibition = new Exhibition("EX-1", "Ancient Life", "History", "Objects");
        when(artifacts.findById("A-1")).thenReturn(Optional.of(artifact));
        when(exhibitions.findById("EX-1")).thenReturn(Optional.of(exhibition));
        ExhibitionService service = new ExhibitionService(exhibitions, artifacts);
        service.assign("EX-1", "A-1");
        assertTrue(exhibition.getArtifactIds().contains("A-1"));
        service.remove("EX-1", "A-1");
        assertFalse(exhibition.getArtifactIds().contains("A-1"));
        verify(exhibitions, times(2)).save(exhibition);
    }
    @Test void createsExhibitionWithDefaultThemeWhenThemeIsBlank() {
        ExhibitionRepository exhibitions = mock(ExhibitionRepository.class);
        ExhibitionService service = new ExhibitionService(exhibitions, mock(ArtifactRepository.class));
        service.create("  Stories of the Indus  ", "  ", null);
        verify(exhibitions).save(argThat(value -> value.getName().equals("Stories of the Indus")
                && value.getTheme().equals("General")));
    }
    @Test void rejectsUnknownArtifact() {
        ExhibitionService service = new ExhibitionService(mock(ExhibitionRepository.class), mock(ArtifactRepository.class));
        assertThrows(IllegalArgumentException.class, () -> service.assign("EX-1", "missing"));
    }
}
