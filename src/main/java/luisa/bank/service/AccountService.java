package luisa.bank.service;

import luisa.bank.model.Account;
import luisa.bank.model.CheckingAccount;
import luisa.bank.model.SavingsAccount;

/**
 * Service layer that orchestrates account creation and operations,
 * keeping the calling code decoupled from the model classes' internals.
 */
public class AccountService {

    public SavingsAccount createSavingsAccount(float balance, float annualRate) {
        return new SavingsAccount(balance, annualRate);
    }

    public CheckingAccount createCheckingAccount(float balance, float annualRate) {
        return new CheckingAccount(balance, annualRate);
    }

    public void deposit(Account account, float amount) {
        account.deposit(amount);
    }

    public void withdraw(Account account, float amount) {
        account.withdraw(amount);
    }

    public void generateMonthlyStatement(Account account) {
        account.monthlyStatement();
    }

    public String printAccount(Account account) {
        return account.print();
    }
}