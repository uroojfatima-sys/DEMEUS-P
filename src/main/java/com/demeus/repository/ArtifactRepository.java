package com.demeus.repository;
import com.demeus.model.Artifact; import java.util.List; import java.util.Optional;
public interface ArtifactRepository { List<Artifact> findAll(); Optional<Artifact> findById(String id); void save(Artifact artifact); void delete(String id); }
