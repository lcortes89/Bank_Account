package luisa.bank.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AccountTest {

    private static final double DELTA = 0.001d;
    private Account account;

    @BeforeEach
    void setUp() {
        account = new Account(100000f, 12f);
    }

    @Test
    void constructorInitializesAttributes() {
        assertThat((double) account.balance, is(closeTo(100000d, DELTA)));
        assertThat((double) account.annualRate, is(closeTo(12d, DELTA)));
        assertThat(account.numberOfDeposits, is(equalTo(0)));
        assertThat(account.numberOfWithdrawals, is(equalTo(0)));
        assertThat((double) account.monthlyFee, is(closeTo(0d, DELTA)));
    }

    @Test
    void depositUpdatesBalanceAndCounter() {
        account.deposit(5000f);
        assertThat((double) account.balance, is(closeTo(105000d, DELTA)));
        assertThat(account.numberOfDeposits, is(equalTo(1)));
    }

    @Test
    void depositWithNonPositiveAmountThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0f));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-10f));
    }

    @Test
    void withdrawUpdatesBalanceAndCounter() {
        account.withdraw(20000f);
        assertThat((double) account.balance, is(closeTo(80000d, DELTA)));
        assertThat(account.numberOfWithdrawals, is(equalTo(1)));
    }

    @Test
    void withdrawMoreThanBalanceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(200000f));
        assertThat((double) account.balance, is(closeTo(100000d, DELTA)));
        assertThat(account.numberOfWithdrawals, is(equalTo(0)));
    }

    @Test
    void withdrawWithNonPositiveAmountThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0f));
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-5f));
    }

    @Test
    void calculateMonthlyInterestAddsToBalance() {
        account.calculateMonthlyInterest();
        // interest = 100000 * (12/100) / 12 = 1000
        assertThat((double) account.balance, is(closeTo(101000d, DELTA)));
    }

    @Test
    void monthlyStatementSubtractsFeeAndCalculatesInterest() {
        account.monthlyFee = 2000f;
        account.monthlyStatement();
        // balance after fee: 98000, interest = 98000*0.12/12 = 980
        assertThat((double) account.balance, is(closeTo(98980d, DELTA)));
    }

    @Test
    void printContainsAttributeValues() {
        account.deposit(1000f);
        account.withdraw(500f);
        String result = account.print();
        assertThat(result, allOf(
                containsString("Balance"),
                containsString("Number of deposits: 1"),
                containsString("Number of withdrawals: 1"),
                containsString("Annual rate"),
                containsString("Monthly fee")
        ));
    }
}
