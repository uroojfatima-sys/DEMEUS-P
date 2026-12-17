package com.demeus.model;
import java.util.ArrayList; import java.util.List;
public class Exhibition {
 private String id,name,theme,description; private List<String> artifactIds=new ArrayList<>();
 public Exhibition(String id,String name,String theme,String description){this.id=id;this.name=name;this.theme=theme;this.description=description;}
 public String getId(){return id;} public String getName(){return name;} public String getTheme(){return theme;} public String getDescription(){return description;} public List<String> getArtifactIds(){return artifactIds;}
 public void addArtifact(String artifactId){if(!artifactIds.contains(artifactId))artifactIds.add(artifactId);} public void removeArtifact(String artifactId){artifactIds.remove(artifactId);}
}
