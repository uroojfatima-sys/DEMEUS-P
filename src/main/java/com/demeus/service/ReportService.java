package com.demeus.service;
import com.demeus.model.*; import com.demeus.repository.*; import java.util.*; import java.util.stream.Collectors;
public class ReportService {
 private final ArtifactRepository artifacts; private final ExhibitionRepository exhibitions; private final PreservationService preservation;
 public ReportService(ArtifactRepository a,ExhibitionRepository e,PreservationService p){artifacts=a;exhibitions=e;preservation=p;}
 public long total(){return artifacts.findAll().size();} public long exhibitionsCount(){return exhibitions.findAll().size();}
 public Map<String,Long> byCategory(){return artifacts.findAll().stream().collect(Collectors.groupingBy(a->pretty(a.getCategory().name()),TreeMap::new,Collectors.counting()));}
 public Map<String,Long> byCondition(){return artifacts.findAll().stream().collect(Collectors.groupingBy(a->pretty(a.getCondition().name()),TreeMap::new,Collectors.counting()));}
 public List<Artifact> attention(){return artifacts.findAll().stream().filter(a->preservation.priority(a.getCondition()).equals("High")||preservation.priority(a.getCondition()).equals("Urgent")).toList();}
 public Map<String,Long> byPriority(){return artifacts.findAll().stream().collect(Collectors.groupingBy(a->preservation.priority(a.getCondition()),TreeMap::new,Collectors.counting()));}
 private String pretty(String s){return java.util.Arrays.stream(s.toLowerCase().split("_")).map(x->Character.toUpperCase(x.charAt(0))+x.substring(1)).collect(Collectors.joining(" "));}
}
