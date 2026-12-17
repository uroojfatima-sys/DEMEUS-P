package com.demeus.strategy;
import com.demeus.model.Condition;
public class UrgentPriorityStrategy implements PreservationStrategy { public String priority(){return "Urgent";} public String recommendation(){return "Highlight for immediate staff attention.";} public boolean supports(Condition c){return c==Condition.CRITICAL;} }
