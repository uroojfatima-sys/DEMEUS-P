package com.demeus.service;

import com.demeus.exception.ArtifactValidationException;
import com.demeus.factory.ArtifactFactory;
import com.demeus.model.Artifact;
import com.demeus.model.ArtifactCategory;
import com.demeus.model.Condition;
import com.demeus.observer.CollectionEvent;
import com.demeus.observer.CollectionObserver;
import com.demeus.repository.ArtifactRepository;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Coordinates artifact use cases; persistence and presentation remain separate. */
public class ArtifactService {
    private final ArtifactRepository repository;
    private final PreservationService preservation;
    private final ArtifactFactory factory = new ArtifactFactory();
    private final List<CollectionObserver> observers = new ArrayList<>();

    public ArtifactService(ArtifactRepository repository, PreservationService preservation) {
        this.repository = repository;
        this.preservation = preservation;
    }

    public void addObserver(CollectionObserver observer) {
        if (observer == null) throw new IllegalArgumentException("Observer is required.");
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        CollectionEvent event = new CollectionEvent(message);
        List.copyOf(observers).forEach(observer -> observer.onCollectionChanged(event));
    }

    public List<Artifact> all() { return repository.findAll(); }
    public Optional<Artifact> find(String id) { return repository.findById(id); }

    public void create(String id, String title, ArtifactCategory category, String origin,
            String era, int year, String description, Condition condition) {
        validate(id, title, category, origin, era, year, condition);
        String normalizedId = id.trim();
        if (repository.findById(normalizedId).isPresent()) {
            throw new ArtifactValidationException("Artifact ID already exists.");
        }
        repository.save(factory.create(normalizedId, title.trim(), category, origin.trim(),
                era.trim(), year, description == null ? "" : description.trim(), condition));
        notifyObservers("Artifact added");
    }

    public void update(String oldId, String id, String title, ArtifactCategory category,
            String origin, String era, int year, String description, Condition condition) {
        if (oldId == null || repository.findById(oldId).isEmpty()) {
            throw new ArtifactValidationException("The artifact to update could not be found.");
        }
        validate(id, title, category, origin, era, year, condition);
        String normalizedId = id.trim();
        if (!oldId.equals(normalizedId) && repository.findById(normalizedId).isPresent()) {
            throw new ArtifactValidationException("Artifact ID already exists.");
        }
        repository.delete(oldId);
        repository.save(factory.create(normalizedId, title.trim(), category, origin.trim(),
                era.trim(), year, description == null ? "" : description.trim(), condition));
        notifyObservers("Artifact updated");
    }

    public void delete(String id) {
        if (id == null || repository.findById(id).isEmpty()) {
            throw new ArtifactValidationException("Artifact not found.");
        }
        repository.delete(id);
        notifyObservers("Artifact deleted");
    }

    private void validate(String id, String title, ArtifactCategory category, String origin,
            String era, int year, Condition condition) {
        if (blank(id) || blank(title) || category == null || blank(origin)
                || blank(era) || condition == null) {
            throw new ArtifactValidationException("Please complete all required fields.");
        }
        if (year < 0 || year > Year.now().getValue()) {
            throw new ArtifactValidationException("Enter a valid discovery/acquisition year.");
        }
    }

    private boolean blank(String value) { return value == null || value.trim().isEmpty(); }
    public String priority(Artifact artifact) { return preservation.priority(artifact.getCondition()); }
    public String recommendation(Artifact artifact) {
        return preservation.recommendation(artifact.getCondition());
    }
}
