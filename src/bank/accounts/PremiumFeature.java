package bank.accounts;

public class PremiumFeature extends AccountDecorator {
    public PremiumFeature(Account account) {
        super(account);
    }

    @Override
    public void open() {
        super.open();
        System.out.println("Premium service activated (priority support, higher limits).");
    }
}