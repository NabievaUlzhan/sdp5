package bank.accounts;

public class CashbackFeature extends AccountDecorator {
    public CashbackFeature(Account account) {
        super(account);
    }

    @Override
    public void open() {
        super.open();
        System.out.println("Cashback feature opened");
    }
}