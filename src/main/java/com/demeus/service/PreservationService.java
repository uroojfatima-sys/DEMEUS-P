package com.demeus.service;
import com.demeus.model.Condition; import com.demeus.strategy.*; import java.util.List;
public class PreservationService {
 private final List<PreservationStrategy> strategies=List.of(new LowPriorityStrategy(),new MediumPriorityStrategy(),new HighPriorityStrategy(),new UrgentPriorityStrategy());
 public PreservationStrategy forCondition(Condition condition){return strategies.stream().filter(s->s.supports(condition)).findFirst().orElseThrow();}
 public String priority(Condition condition){return forCondition(condition).priority();}
 public String recommendation(Condition condition){return forCondition(condition).recommendation();}
}
