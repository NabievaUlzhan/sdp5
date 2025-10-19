package bank.facade;

public class LoanService {
    public void requestLoan(String name, double amount) {
        System.out.println(name + " requested a loan of $" + amount);
    }
}