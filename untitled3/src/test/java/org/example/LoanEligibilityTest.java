package org.example;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
class LoanEligibilityTest {
    @Test
    void eligibilityRules_shouldValidateScoreAndIncome() {
        assertTrue(LoanEligibility.isCreditScoreAcceptable(600));
        assertFalse(LoanEligibility.isCreditScoreAcceptable(599));
        assertTrue(LoanEligibility.isIncomeSufficient(100000.0, 2000.0));
        assertFalse(LoanEligibility.isIncomeSufficient(150000.0, 2000.0));
        assertTrue(LoanEligibility.isEligible(700, 100000.0, 5000.0));
        assertFalse(LoanEligibility.isEligible(500, 100000.0, 5000.0));
    }
    @Test
    void approvedRate_shouldAddPremiumForLowerScores() {
        assertEquals(8.5, LoanEligibility.approvedRate(760, 8.5), 0.0001);
        assertEquals(10.5, LoanEligibility.approvedRate(700, 8.5), 0.0001);
    }
    @Test
    void rejectionReason_shouldPrioritizeCreditScoreThenIncome() {
        assertEquals("Credit score must be at least 600.", LoanEligibility.rejectionReason(599, 100000.0, 5000.0));
        assertEquals("Principal exceeds allowed limit (income x 60).", LoanEligibility.rejectionReason(650, 400000.0, 5000.0));
        assertEquals("", LoanEligibility.rejectionReason(700, 100000.0, 5000.0));
    }
}
