package bank.accounts;

public class InsuranceFeature extends AccountDecorator {
    public InsuranceFeature(Account account) {
        super(account);
    }

    @Override
    public void open() {
        super.open();
        System.out.println("Account insurance feature added");
    }
}