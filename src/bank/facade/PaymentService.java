package bank.facade;

public class PaymentService {
    public void makePayment(String from, String to, double amount) {
        System.out.println("Payment of $" + amount + " made from " + from + " to " + to);
    }
}
