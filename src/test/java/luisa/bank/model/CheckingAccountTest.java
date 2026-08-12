package luisa.bank.model;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CheckingAccountTest {

    private static final double DELTA = 0.001d;

    @Test
    void constructorInitializesOverdraftAtZero() {
        CheckingAccount account = new CheckingAccount(10000f, 5f);
        assertThat((double) account.getOverdraft(), is(closeTo(0d, DELTA)));
    }

    @Test
    void withdrawWithinBalanceDoesNotGenerateOverdraft() {
        CheckingAccount account = new CheckingAccount(10000f, 5f);
        account.withdraw(4000f);
        assertThat((double) account.balance, is(closeTo(6000d, DELTA)));
        assertThat((double) account.getOverdraft(), is(closeTo(0d, DELTA)));
        assertThat(account.numberOfWithdrawals, is(equalTo(1)));
    }

    @Test
    void withdrawMoreThanBalanceGeneratesOverdraft() {
        CheckingAccount account = new CheckingAccount(10000f, 5f);
        account.withdraw(15000f);
        assertThat((double) account.balance, is(closeTo(0d, DELTA)));
        assertThat((double) account.getOverdraft(), is(closeTo(5000d, DELTA)));
        assertThat(account.numberOfWithdrawals, is(equalTo(1)));
    }

    @Test
    void withdrawWithNonPositiveAmountThrowsException() {
        CheckingAccount account = new CheckingAccount(10000f, 5f);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(0f));
    }

    @Test
    void depositPartiallyReducesOverdraft() {
        CheckingAccount account = new CheckingAccount(10000f, 5f);
        account.withdraw(15000f); // balance=0, overdraft=5000
        account.deposit(2000f); // balance=2000, not enough to cover the overdraft
        assertThat((double) account.balance, is(closeTo(0d, DELTA)));
        assertThat((double) account.getOverdraft(), is(closeTo(3000d, DELTA)));
    }

    @Test
    void depositFullyCoversOverdraft() {
        CheckingAccount account = new CheckingAccount(10000f, 5f);
        account.withdraw(15000f); // balance=0, overdraft=5000
        account.deposit(8000f); // balance=8000, covers the 5000 overdraft
        assertThat((double) account.balance, is(closeTo(3000d, DELTA)));
        assertThat((double) account.getOverdraft(), is(closeTo(0d, DELTA)));
    }

    @Test
    void depositWithoutOverdraftOnlyIncreasesBalance() {
        CheckingAccount account = new CheckingAccount(10000f, 5f);
        account.deposit(1000f);
        assertThat((double) account.balance, is(closeTo(11000d, DELTA)));
        assertThat((double) account.getOverdraft(), is(closeTo(0d, DELTA)));
    }

    @Test
    void monthlyStatementCalculatesInterestAndSubtractsFee() {
        CheckingAccount account = new CheckingAccount(10000f, 12f);
        account.monthlyFee = 1000f;
        account.monthlyStatement();
        // balance after fee: 9000, interest = 9000*0.12/12 = 90
        assertThat((double) account.balance, is(closeTo(9090d, DELTA)));
    }

    @Test
    void printReturnsBalanceFeeTransactionsAndOverdraft() {
        CheckingAccount account = new CheckingAccount(10000f, 5f);
        account.withdraw(15000f);
        account.deposit(1000f);
        String result = account.print();
        assertThat(result, allOf(
                containsString("Balance"),
                containsString("Monthly fee"),
                containsString("Transactions: 2"),
                containsString("Overdraft")
        ));
    }
}