package luisa.bank.model;

public class Account {

    protected float balance;
    protected int numberOfDeposits = 0;
    protected int numberOfWithdrawals = 0;
    protected float annualRate;
    protected float monthlyFee = 0;

    public Account(float balance, float annualRate) {
        this.balance = balance;
        this.annualRate = annualRate;
    }

    public void deposit(float amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("The deposit amount must be positive");
        }
        this.balance += amount;
        this.numberOfDeposits++;
    }

    public void withdraw(float amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("The withdrawal amount must be positive");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient balance to complete the withdrawal");
        }
        this.balance -= amount;
        this.numberOfWithdrawals++;
    }

    public void calculateMonthlyInterest() {
        float monthlyInterest = this.balance * (this.annualRate / 100f) / 12f;
        this.balance += monthlyInterest;
    }

    public void monthlyStatement() {
        this.balance -= this.monthlyFee;
        calculateMonthlyInterest();
    }

    public String print() {
        return "Balance: " + this.balance
                + ", Number of deposits: " + this.numberOfDeposits
                + ", Number of withdrawals: " + this.numberOfWithdrawals
                + ", Annual rate: " + this.annualRate
                + ", Monthly fee: " + this.monthlyFee;
    }
}