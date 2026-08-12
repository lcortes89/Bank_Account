package luisa.bank.model;

public class SavingsAccount extends Account {

    protected boolean active;

    public SavingsAccount(float balance, float annualRate) {
        super(balance, annualRate);
        updateStatus();
    }

    private void updateStatus() {
        this.active = this.balance >= 10000;
    }

    @Override
    public void deposit(float amount) {
        if (this.active) {
            super.deposit(amount);
            updateStatus();
        }
    }

    @Override
    public void withdraw(float amount) {
        if (this.active) {
            super.withdraw(amount);
            updateStatus();
        }
    }

    @Override
    public void monthlyStatement() {
        if (this.numberOfWithdrawals > 4) {
            int additionalWithdrawals = this.numberOfWithdrawals - 4;
            this.monthlyFee = additionalWithdrawals * 1000f;
        }
        super.monthlyStatement();
        updateStatus();
    }

    public boolean isActive() {
        return this.active;
    }

    @Override
    public String print() {
        int transactions = this.numberOfDeposits + this.numberOfWithdrawals;
        return "Balance: " + this.balance
                + ", Monthly fee: " + this.monthlyFee
                + ", Transactions: " + transactions;
    }
}