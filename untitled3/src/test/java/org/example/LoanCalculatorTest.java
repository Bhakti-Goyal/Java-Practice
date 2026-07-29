package org.example;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
class LoanCalculatorTest {
    @Test
    void calculateEmi_shouldReturnStandardAmortizedPayment() {
        double emi = LoanCalculator.calculateEmi(100000.0, 12.0, 12);
        assertEquals(8884.88, emi, 0.02);
    }
    @Test
    void calculateEmi_shouldSupportZeroInterestLoans() {
        double emi = LoanCalculator.calculateEmi(6000.0, 0.0, 12);
        assertEquals(500.0, emi, 0.0001);
    }
    @Test
    void calculateEmi_shouldRejectInvalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> LoanCalculator.calculateEmi(0.0, 12.0, 12));
        assertThrows(IllegalArgumentException.class, () -> LoanCalculator.calculateEmi(1000.0, -1.0, 12));
        assertThrows(IllegalArgumentException.class, () -> LoanCalculator.calculateEmi(1000.0, 12.0, 0));
    }
    @Test
    void feeAndBalanceHelpers_shouldComputeExpectedValues() {
        double fee = LoanCalculator.processingFee(100000.0, 1.0);
        double net = LoanCalculator.netDisbursed(100000.0, fee);
        double interest = LoanCalculator.interestComponent(100000.0, 12.0);
        double principal = LoanCalculator.principalComponent(5000.0, interest);
        double outstanding = LoanCalculator.outstandingAfterPayment(100000.0, principal);
        assertEquals(1000.0, fee, 0.0001);
        assertEquals(99000.0, net, 0.0001);
        assertEquals(1000.0, interest, 0.0001);
        assertEquals(4000.0, principal, 0.0001);
        assertEquals(96000.0, outstanding, 0.0001);
    }
}
