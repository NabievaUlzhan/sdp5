package bank.app;

import bank.accounts.*;
import bank.facade.BankSystemFacade;

public class Main {
    public static void main(String[] args) {
        //decorator
        Account base = new BaseAccount(1000);
        Account premium = new PremiumFeature(new CashbackFeature(new InsuranceFeature(base)));
        premium.open();
        System.out.println("Current balance: $" + premium.getBalance());
        System.out.println();

        //facade
        BankSystemFacade bankFacade = new BankSystemFacade();
        bankFacade.openAccount("Ulzhan");
        bankFacade.transferMoney("Ulzhan", "Adam", 250);
        bankFacade.applyForLoan("Ulzhan", 5000);
    }
}
