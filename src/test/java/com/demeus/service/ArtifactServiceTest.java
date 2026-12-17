package com.demeus.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import com.demeus.exception.ArtifactValidationException;
import com.demeus.model.ArtifactCategory;
import com.demeus.model.Condition;
import com.demeus.observer.CollectionEvent;
import com.demeus.repository.ArtifactRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ArtifactServiceTest {
    private ArtifactRepository repository;
    private ArtifactService service;
    @BeforeEach void setUp() {
        repository = mock(ArtifactRepository.class);
        service = new ArtifactService(repository, new PreservationService());
    }
    @Test void createsValidArtifactAndNotifiesObserver() {
        when(repository.findById("A-1")).thenReturn(Optional.empty());
        final CollectionEvent[] event = new CollectionEvent[1];
        service.addObserver(value -> event[0] = value);
        service.create(" A-1 ", " Bronze Bowl ", ArtifactCategory.POTTERY, "Sindh",
                "Indus Valley", 1900, "Ancient vessel", Condition.GOOD_STABLE);
        verify(repository).save(argThat(a -> a.getId().equals("A-1") && a.getTitle().equals("Bronze Bowl")));
        assertEquals("Artifact added", event[0].message());
    }
    @Test void rejectsDuplicateId() {
        when(repository.findById("A-1")).thenReturn(Optional.of(mock(com.demeus.model.Artifact.class)));
        assertThrows(ArtifactValidationException.class, () -> service.create("A-1", "Bowl",
                ArtifactCategory.POTTERY, "Sindh", "Ancient", 1000, "", Condition.DAMAGED));
        verify(repository, never()).save(any());
    }
    @Test void rejectsMissingFieldsAndFutureYear() {
        assertThrows(ArtifactValidationException.class, () -> service.create("", "Bowl",
                ArtifactCategory.POTTERY, "Sindh", "Ancient", 1000, "", Condition.DAMAGED));
        assertThrows(ArtifactValidationException.class, () -> service.create("A-2", "Bowl",
                ArtifactCategory.POTTERY, "Sindh", "Ancient", 9999, "", Condition.DAMAGED));
        verify(repository, never()).save(any());
    }
    @Test void updateRequiresExistingArtifact() {
        when(repository.findById("missing")).thenReturn(Optional.empty());
        assertThrows(ArtifactValidationException.class, () -> service.update("missing", "A-2", "Bowl",
                ArtifactCategory.POTTERY, "Sindh", "Ancient", 1000, "", Condition.DAMAGED));
    }
    @Test void updatesAndDeletesExistingArtifact() {
        when(repository.findById("A-1")).thenReturn(Optional.of(mock(com.demeus.model.Artifact.class)));
        service.update("A-1", "A-2", "Updated Bowl", ArtifactCategory.POTTERY,
                "Sindh", "Ancient", 1900, "Updated", Condition.MINOR_DAMAGE);
        verify(repository).delete("A-1");
        verify(repository).save(argThat(a -> a.getId().equals("A-2") && a.getTitle().equals("Updated Bowl")));
        when(repository.findById("A-2")).thenReturn(Optional.of(mock(com.demeus.model.Artifact.class)));
        service.delete("A-2");
        verify(repository).delete("A-2");
    }
    @Test void deleteRequiresExistingArtifact() {
        when(repository.findById("A-1")).thenReturn(Optional.empty());
        assertThrows(ArtifactValidationException.class, () -> service.delete("A-1"));
    }
}
