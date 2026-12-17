package com.demeus.repository;
import com.demeus.model.Exhibition; import com.google.gson.reflect.TypeToken; import java.nio.file.Path; import java.util.*;
public class JsonExhibitionRepository implements ExhibitionRepository {
 private final Path path; private final JsonFileAdapter adapter=new JsonFileAdapter(); private final Map<String,Exhibition> records=new LinkedHashMap<>();
 public JsonExhibitionRepository(Path path){this.path=path;List<Exhibition> loaded=adapter.read(path,new TypeToken<List<Exhibition>>(){}.getType(),new ArrayList<>());for(Exhibition e:loaded)records.put(e.getId(),e);}
 private void persist(){adapter.write(path,new ArrayList<>(records.values()));}
 public List<Exhibition> findAll(){return new ArrayList<>(records.values());} public Optional<Exhibition> findById(String id){return Optional.ofNullable(records.get(id));} public void save(Exhibition e){records.put(e.getId(),e);persist();}
}
