package com.demeus.strategy;
import com.demeus.model.Condition;
public class MediumPriorityStrategy implements PreservationStrategy { public String priority(){return "Medium";} public String recommendation(){return "Recommend preventive care and a follow-up inspection.";} public boolean supports(Condition c){return c==Condition.MINOR_DAMAGE;} }
