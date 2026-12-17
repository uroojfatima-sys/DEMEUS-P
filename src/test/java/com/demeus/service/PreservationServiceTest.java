package com.demeus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.demeus.model.Condition;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PreservationServiceTest {
    private final PreservationService service = new PreservationService();
    @ParameterizedTest
    @CsvSource({"GOOD_STABLE,Low", "MINOR_DAMAGE,Medium", "DAMAGED,High", "CRITICAL,Urgent"})
    void mapsEveryConditionToExpectedPriority(Condition condition, String priority) {
        assertEquals(priority, service.priority(condition));
    }
    @ParameterizedTest
    @CsvSource({"GOOD_STABLE,Routine monitoring", "MINOR_DAMAGE,preventive care",
            "DAMAGED,timely conservation", "CRITICAL,immediate staff attention"})
    void providesUsefulRecommendation(Condition condition, String phrase) {
        org.junit.jupiter.api.Assertions.assertTrue(service.recommendation(condition).contains(phrase));
    }
}
