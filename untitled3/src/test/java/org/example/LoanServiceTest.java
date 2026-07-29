package org.example;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
class LoanServiceTest {
    private final LoanService loanService = new LoanService();
    @Test
    void applyForLoan_shouldCreateApprovedAccount() {
        LoanAccount account = loanService.applyForLoan(
            " Alice ",
            780,
            5000.0,
            100000.0,
            12,
            LoanProduct.HOME
        );
        assertEquals("Alice", account.getBorrower());
        assertEquals(LoanProduct.HOME, account.getProduct());
        assertEquals(780, account.getCreditScore());
        assertEquals(5000.0, account.getMonthlyIncome(), 0.0001);
        assertEquals(100000.0, account.getPrincipal(), 0.0001);
        assertEquals(12, account.getTenureMonths());
        assertEquals(8.5, account.getAnnualRatePct(), 0.0001);
        assertEquals(500.0, account.getProcessingFee(), 0.0001);
        assertEquals(99500.0, account.getNetDisbursed(), 0.0001);
        assertTrue(account.isActive());
        assertEquals(0, account.getEmisPaid());
        assertEquals(100000.0, account.getOutstanding(), 0.0001);
        assertTrue(account.getEmi() > 0);
    }
    @Test
    void applyForLoan_shouldRejectIneligibleApplications() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> loanService.applyForLoan("Bob", 550, 5000.0, 100000.0, 12, LoanProduct.CAR)
        );
        assertEquals("Credit score must be at least 600.", ex.getMessage());
    }
    @Test
    void payEmis_shouldReduceOutstandingAndCloseLoanWhenTenureIsCompleted() {
        LoanAccount account = loanService.applyForLoan(
            "Charlie",
            760,
            10000.0,
            120000.0,
            12,
            LoanProduct.CAR
        );
        loanService.payEmis(account, 3);
        assertTrue(account.isActive());
        assertEquals(3, account.getEmisPaid());
        assertTrue(account.getOutstanding() > 0.0);
        assertTrue(account.getOutstanding() < account.getPrincipal());
        loanService.payEmis(account, 9);
        assertFalse(account.isActive());
        assertEquals(12, account.getEmisPaid());
        assertEquals(0.0, account.getOutstanding(), 0.0001);
    }
    @Test
    void payEmis_shouldRejectInvalidCount() {
        LoanAccount account = loanService.applyForLoan(
            "Diana",
            760,
            10000.0,
            50000.0,
            12,
            LoanProduct.PERSONAL
        );
        assertThrows(IllegalArgumentException.class, () -> loanService.payEmis(account, 0));
        assertThrows(IllegalArgumentException.class, () -> loanService.payEmis(null, 1));
    }
}
