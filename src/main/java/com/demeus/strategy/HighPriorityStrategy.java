package com.demeus.strategy;
import com.demeus.model.Condition;
public class HighPriorityStrategy implements PreservationStrategy { public String priority(){return "High";} public String recommendation(){return "Flag for timely conservation review.";} public boolean supports(Condition c){return c==Condition.DAMAGED;} }
