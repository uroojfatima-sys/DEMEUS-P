package com.demeus.repository;
import com.demeus.model.Exhibition; import java.util.List; import java.util.Optional;
public interface ExhibitionRepository { List<Exhibition> findAll(); Optional<Exhibition> findById(String id); void save(Exhibition exhibition); }
