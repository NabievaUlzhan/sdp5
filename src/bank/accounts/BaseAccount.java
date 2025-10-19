package bank.accounts;

public class BaseAccount implements Account {
    private double balance;

    public BaseAccount(double balance) {
        this.balance = balance;
    }

    @Override
    public void open() {
        System.out.println("Basic bank account opened.");
    }

    @Override
    public double getBalance() {
        return balance;
    }
}
