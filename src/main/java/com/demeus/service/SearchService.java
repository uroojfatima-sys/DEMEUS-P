package com.demeus.service;

import com.demeus.model.Artifact;
import com.demeus.model.ArtifactCategory;
import com.demeus.model.Condition;
import com.demeus.repository.ArtifactRepository;
import java.util.List;

/** Read-only collection search and filtering use case. */
public class SearchService {
    private final ArtifactRepository repository;
    public SearchService(ArtifactRepository repository) { this.repository = repository; }

    public List<Artifact> search(String query, ArtifactCategory category, String era,
            Condition condition) {
        String normalizedQuery = query == null ? "" : query.trim().toLowerCase();
        String normalizedEra = era == null ? "" : era.trim();
        return repository.findAll().stream()
                .filter(artifact -> normalizedQuery.isEmpty()
                        || artifact.getId().toLowerCase().contains(normalizedQuery)
                        || artifact.getTitle().toLowerCase().contains(normalizedQuery))
                .filter(artifact -> category == null || artifact.getCategory() == category)
                .filter(artifact -> normalizedEra.isEmpty() || normalizedEra.equalsIgnoreCase("All eras")
                        || artifact.getEra().equalsIgnoreCase(normalizedEra))
                .filter(artifact -> condition == null || artifact.getCondition() == condition)
                .toList();
    }
}
