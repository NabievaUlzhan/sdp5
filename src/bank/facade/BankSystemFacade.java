package bank.facade;

public class BankSystemFacade {
    private final AccountService accountService;
    private final LoanService loanService;
    private final PaymentService paymentService;
    private final SecurityService securityService;

    public BankSystemFacade() {
        accountService = new AccountService();
        loanService = new LoanService();
        paymentService = new PaymentService();
        securityService = new SecurityService();
    }

    public void openAccount(String name) {
        securityService.verifyUser(name);
        accountService.createAccount(name);
        System.out.println("Account successfully opened for " + name + ".\n");
    }

    public void transferMoney(String from, String to, double amount) {
        securityService.verifyUser(from);
        paymentService.makePayment(from, to, amount);
        System.out.println("Transfer complete.\n");
    }

    public void applyForLoan(String name, double amount) {
        securityService.verifyUser(name);
        loanService.requestLoan(name, amount);
        System.out.println("Loan request complete.\n");
    }
}
