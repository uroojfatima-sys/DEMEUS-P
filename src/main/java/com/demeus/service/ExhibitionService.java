package com.demeus.service;

import com.demeus.model.Artifact;
import com.demeus.model.Exhibition;
import com.demeus.repository.ArtifactRepository;
import com.demeus.repository.ExhibitionRepository;
import java.util.List;
import java.util.UUID;

/** Coordinates exhibition creation and artifact membership. */
public class ExhibitionService {
    private final ExhibitionRepository exhibitions;
    private final ArtifactRepository artifacts;
    public ExhibitionService(ExhibitionRepository exhibitions, ArtifactRepository artifacts) {
        this.exhibitions = exhibitions;
        this.artifacts = artifacts;
    }
    public List<Exhibition> all() { return exhibitions.findAll(); }
    public void create(String name, String theme, String description) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Exhibition name is required.");
        String id = "EX-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        exhibitions.save(new Exhibition(id, name.trim(), theme == null || theme.isBlank()
                ? "General" : theme.trim(), description == null ? "" : description.trim()));
    }
    public void assign(String exhibitionId, String artifactId) {
        Artifact artifact = artifacts.findById(artifactId)
                .orElseThrow(() -> new IllegalArgumentException("Select a valid artifact."));
        Exhibition exhibition = exhibitions.findById(exhibitionId)
                .orElseThrow(() -> new IllegalArgumentException("Exhibition not found."));
        exhibition.addArtifact(artifact.getId());
        exhibitions.save(exhibition);
    }
    public void remove(String exhibitionId, String artifactId) {
        Exhibition exhibition = exhibitions.findById(exhibitionId)
                .orElseThrow(() -> new IllegalArgumentException("Exhibition not found."));
        exhibition.removeArtifact(artifactId);
        exhibitions.save(exhibition);
    }
}
