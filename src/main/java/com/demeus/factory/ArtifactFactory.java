package com.demeus.factory;
import com.demeus.model.*;
public class ArtifactFactory {
 public Artifact create(String id,String title,ArtifactCategory category,String origin,String era,int year,String description,Condition condition){
  return switch(category){case PAINTING -> new Painting(id,title,category,origin,era,year,description,condition);case SCULPTURE -> new Sculpture(id,title,category,origin,era,year,description,condition);case COIN -> new Coin(id,title,category,origin,era,year,description,condition);default -> new BasicArtifact(id,title,category,origin,era,year,description,condition);};
 }
}
