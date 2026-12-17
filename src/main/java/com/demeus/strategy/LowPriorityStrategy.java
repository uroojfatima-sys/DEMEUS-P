package com.demeus.strategy;
import com.demeus.model.Condition;
public class LowPriorityStrategy implements PreservationStrategy { public String priority(){return "Low";} public String recommendation(){return "Routine monitoring; no immediate action suggested.";} public boolean supports(Condition c){return c==Condition.GOOD_STABLE;} }
