package luisa.bank.model;

public class CheckingAccount extends Account {

    protected float overdraft = 0;

    public CheckingAccount(float balance, float annualRate) {
        super(balance, annualRate);
    }

    @Override
    public void withdraw(float amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("The withdrawal amount must be positive");
        }
        if (amount > this.balance) {
            this.overdraft += (amount - this.balance);
            this.balance = 0;
        } else {
            this.balance -= amount;
        }
        this.numberOfWithdrawals++;
    }

    @Override
    public void deposit(float amount) {
        super.deposit(amount);
        if (this.overdraft > 0) {
            if (this.balance >= this.overdraft) {
                this.balance -= this.overdraft;
                this.overdraft = 0;
            } else {
                this.overdraft -= this.balance;
                this.balance = 0;
            }
        }
    }

    @Override
    public void monthlyStatement() {
        super.monthlyStatement();
    }

    public float getOverdraft() {
        return this.overdraft;
    }

    @Override
    public String print() {
        int transactions = this.numberOfDeposits + this.numberOfWithdrawals;
        return "Balance: " + this.balance
                + ", Monthly fee: " + this.monthlyFee
                + ", Transactions: " + transactions
                + ", Overdraft: " + this.overdraft;
    }
}