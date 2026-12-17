package com.demeus.repository;
import com.demeus.model.*; import com.google.gson.reflect.TypeToken; import java.nio.file.Path; import java.util.*;
public class JsonArtifactRepository implements ArtifactRepository {
 private final Path path; private final JsonFileAdapter adapter=new JsonFileAdapter(); private final Map<String,Artifact> records=new LinkedHashMap<>();
 public JsonArtifactRepository(Path path){this.path=path; load();}
 private void load(){List<Map<String,Object>> rows=adapter.read(path,new TypeToken<List<Map<String,Object>>>(){}.getType(),new ArrayList<>()); for(Map<String,Object> m:rows){String id=String.valueOf(m.get("id")); ArtifactCategory c=ArtifactCategory.valueOf(String.valueOf(m.get("category"))); Artifact a=new com.demeus.factory.ArtifactFactory().create(id,String.valueOf(m.get("title")),c,String.valueOf(m.get("origin")),String.valueOf(m.get("era")),((Number)m.get("year")).intValue(),String.valueOf(m.get("description")),Condition.valueOf(String.valueOf(m.get("condition"))));records.put(id,a);}}
 private void persist(){List<Map<String,Object>> rows=new ArrayList<>();for(Artifact a:records.values()){Map<String,Object> m=new LinkedHashMap<>();m.put("id",a.getId());m.put("title",a.getTitle());m.put("category",a.getCategory().name());m.put("origin",a.getOrigin());m.put("era",a.getEra());m.put("year",a.getYear());m.put("description",a.getDescription());m.put("condition",a.getCondition().name());rows.add(m);}adapter.write(path,rows);}
 public List<Artifact> findAll(){return new ArrayList<>(records.values());} public Optional<Artifact> findById(String id){return Optional.ofNullable(records.get(id));}
 public void save(Artifact a){records.put(a.getId(),a);persist();} public void delete(String id){records.remove(id);persist();}
}
