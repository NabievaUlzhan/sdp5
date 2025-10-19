package bank.accounts;

public abstract class AccountDecorator implements Account {
    protected Account decoratedAccount;

    public AccountDecorator(Account account) {
        this.decoratedAccount = account;
    }

    @Override
    public void open() {
        decoratedAccount.open();
    }

    @Override
    public double getBalance() {
        return decoratedAccount.getBalance();
    }
}
