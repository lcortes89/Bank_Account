package luisa.bank.service;

import luisa.bank.model.Account;
import luisa.bank.model.CheckingAccount;
import luisa.bank.model.SavingsAccount;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

class AccountServiceTest {

    private static final double DELTA = 0.001d;
    private final AccountService accountService = new AccountService();

    @Test
    void createSavingsAccountReturnsAccountWithGivenValues() {
        SavingsAccount account = accountService.createSavingsAccount(15000f, 3f);
        assertThat(account.isActive(), is(true));
        assertThat(accountService.printAccount(account), containsString("Balance: 15000.0"));
    }

    @Test
    void createCheckingAccountReturnsAccountWithGivenValues() {
        CheckingAccount account = accountService.createCheckingAccount(10000f, 5f);
        assertThat((double) account.getOverdraft(), is(closeTo(0d, DELTA)));
        assertThat(accountService.printAccount(account), containsString("Balance: 10000.0"));
    }

    @Test
    void depositDelegatesToAccount() {
        Account account = accountService.createSavingsAccount(15000f, 3f);
        accountService.deposit(account, 1000f);
        assertThat(accountService.printAccount(account), allOf(
                containsString("Balance: 16000.0"),
                containsString("Transactions: 1")
        ));
    }

    @Test
    void withdrawDelegatesToAccount() {
        Account account = accountService.createCheckingAccount(10000f, 5f);
        accountService.withdraw(account, 4000f);
        assertThat(accountService.printAccount(account), allOf(
                containsString("Balance: 6000.0"),
                containsString("Transactions: 1")
        ));
    }

    @Test
    void generateMonthlyStatementDelegatesToAccount() {
        SavingsAccount account = accountService.createSavingsAccount(50000f, 12f);
        for (int i = 0; i < 5; i++) {
            accountService.withdraw(account, 100f);
        }
        accountService.generateMonthlyStatement(account);
        // 5 withdrawals, 1 additional -> fee = 1000
        assertThat(accountService.printAccount(account), containsString("Monthly fee: 1000.0"));
    }

    @Test
    void printAccountDelegatesToAccount() {
        Account account = accountService.createSavingsAccount(15000f, 3f);
        accountService.deposit(account, 1000f);
        String result = accountService.printAccount(account);
        assertThat(result, allOf(
                containsString("Balance"),
                containsString("Monthly fee"),
                containsString("Transactions: 1")
        ));
    }
}