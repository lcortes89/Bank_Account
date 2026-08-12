package luisa.bank.model;

import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

class SavingsAccountTest {

    private static final double DELTA = 0.001d;

    @Test
    void accountIsInactiveWhenBalanceIsBelow10000() {
        SavingsAccount account = new SavingsAccount(5000f, 3f);
        assertThat(account.isActive(), is(false));
    }

    @Test
    void accountIsActiveWhenBalanceIsAtLeast10000() {
        SavingsAccount account = new SavingsAccount(10000f, 3f);
        assertThat(account.isActive(), is(true));
    }

    @Test
    void depositDoesNothingWhenInactive() {
        SavingsAccount account = new SavingsAccount(5000f, 3f);
        account.deposit(1000f);
        assertThat((double) account.balance, is(closeTo(5000d, DELTA)));
        assertThat(account.numberOfDeposits, is(equalTo(0)));
    }

    @Test
    void depositWorksWhenActiveAndCanActivateAccount() {
        SavingsAccount account = new SavingsAccount(15000f, 3f);
        account.deposit(1000f);
        assertThat((double) account.balance, is(closeTo(16000d, DELTA)));
        assertThat(account.numberOfDeposits, is(equalTo(1)));
        assertThat(account.isActive(), is(true));
    }

    @Test
    void withdrawDoesNothingWhenInactive() {
        SavingsAccount account = new SavingsAccount(5000f, 3f);
        account.withdraw(1000f);
        assertThat((double) account.balance, is(closeTo(5000d, DELTA)));
        assertThat(account.numberOfWithdrawals, is(equalTo(0)));
    }

    @Test
    void withdrawWorksWhenActiveAndCanDeactivateAccount() {
        SavingsAccount account = new SavingsAccount(15000f, 3f);
        account.withdraw(6000f);
        assertThat((double) account.balance, is(closeTo(9000d, DELTA)));
        assertThat(account.numberOfWithdrawals, is(equalTo(1)));
        assertThat(account.isActive(), is(false));
    }

    @Test
    void monthlyStatementHasNoFeeWhenWithdrawalsAreAtMost4() {
        SavingsAccount account = new SavingsAccount(50000f, 12f);
        account.withdraw(1000f);
        account.withdraw(1000f);
        account.monthlyStatement();
        assertThat((double) account.monthlyFee, is(closeTo(0d, DELTA)));
    }

    @Test
    void monthlyStatementChargesFeeForAdditionalWithdrawals() {
        SavingsAccount account = new SavingsAccount(50000f, 12f);
        for (int i = 0; i < 6; i++) {
            account.withdraw(100f);
        }
        account.monthlyStatement();
        // 6 withdrawals, 2 additional -> fee = 2000
        assertThat((double) account.monthlyFee, is(closeTo(2000d, DELTA)));
    }

    @Test
    void printReturnsBalanceFeeAndTransactions() {
        SavingsAccount account = new SavingsAccount(15000f, 3f);
        account.deposit(1000f);
        account.withdraw(500f);
        String result = account.print();
        assertThat(result, allOf(
                containsString("Balance"),
                containsString("Monthly fee"),
                containsString("Transactions: 2")
        ));
    }
}
