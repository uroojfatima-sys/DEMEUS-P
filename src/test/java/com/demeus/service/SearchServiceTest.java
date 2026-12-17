package com.demeus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import com.demeus.model.*;
import com.demeus.repository.ArtifactRepository;
import java.util.List;
import org.junit.jupiter.api.Test;

class SearchServiceTest {
    @Test void searchesCaseInsensitivelyByNameOrIdAndCombinesFilters() {
        ArtifactRepository repository = mock(ArtifactRepository.class);
        Artifact bowl = new BasicArtifact("A-1", "Bronze Bowl", ArtifactCategory.POTTERY,
                "Sindh", "Indus", 1000, "", Condition.DAMAGED);
        Artifact coin = new BasicArtifact("C-2", "Silver Coin", ArtifactCategory.COIN,
                "Punjab", "Mughal", 1700, "", Condition.GOOD_STABLE);
        when(repository.findAll()).thenReturn(List.of(bowl, coin));
        SearchService search = new SearchService(repository);
        assertEquals(1, search.search("BRONZE", null, null, null).size());
        assertEquals(1, search.search("C-2", null, null, null).size());
        assertEquals(1, search.search("", ArtifactCategory.POTTERY, "Indus", Condition.DAMAGED).size());
        assertEquals(2, search.search(null, null, "All eras", null).size());
    }
}
