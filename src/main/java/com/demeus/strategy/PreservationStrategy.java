package com.demeus.strategy;
import com.demeus.model.Condition;
public interface PreservationStrategy { String priority(); String recommendation(); boolean supports(Condition condition); }
