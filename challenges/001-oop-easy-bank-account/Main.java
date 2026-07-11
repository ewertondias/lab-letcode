import model.Client;
import model.CheckingAccount;
import model.BankAccount;
import model.SavingAccount;
import model.Amount;
import exception.InvalidWithdrawAmountException;
import exception.InvalidAmountException;
import exception.InvalidTransferException;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        checkinAccount();
        savingAccount();
        overdraftLimit();
        invalidDepositNegative();
        invalidWithdrawNegative();
        invalidWithdrawExceeds();
        invalidTransferExceeds();
    }

    private static void checkinAccount() {
        System.out.println("Checking account");

        Client petter = Client.pf("Petter", "380.445.598-98");
        BankAccount petterAccount = new CheckingAccount(petter);
        petterAccount.deposit(new Amount(new BigDecimal("100")));
        petterAccount.withdraw(new Amount(new BigDecimal("50")));

        Client john = Client.pf("John", "145.266.898-77");
        BankAccount johnAccount = new CheckingAccount(john);

        petterAccount.transfer(johnAccount, new Amount(new BigDecimal("20")));

        System.out.println(petter.name() + " account " + petterAccount.getId() + " - balance = " + petterAccount.getBalance());
        petterAccount.getStatement().forEach(statement -> {
            System.out.println(statement.getType() + " - " + statement.getAmount() + " - " + statement.getDate());
        });

        System.out.println("");

        System.out.println(john.name() + " account " + johnAccount.getId() + " - balance = " + johnAccount.getBalance());
        johnAccount.getStatement().forEach(statement -> {
            System.out.println(statement.getType() + " - " + statement.getAmount() + " - " + statement.getDate());
        });
    }

    private static void savingAccount() {
        System.out.println("----------------");
        System.out.println("Saving account");

        Client stewart = Client.pf("Stewart", "380.445.598-98");
        BankAccount stewartAccount = new SavingAccount(stewart);
        stewartAccount.deposit(new Amount(new BigDecimal("100")));

        System.out.println(stewart.name() + " account " + stewartAccount.getId() + " - balance with yield = " + stewartAccount.getBalance());
        stewartAccount.getStatement().forEach(statement -> {
            System.out.println(statement.getType() + " - " + statement.getAmount() + " - " + statement.getDate());
        });
    }

    private static void overdraftLimit() {
        System.out.println("----------------");
        System.out.println("Overdraft limit");

        Client mattson = Client.pf("Mattson", "484.321.598-44");
        BankAccount mattsonAccount = new CheckingAccount(mattson);
        mattsonAccount.deposit(new Amount(new BigDecimal("200")));
        mattsonAccount.withdraw(new Amount(new BigDecimal("300")));

        System.out.println(mattson.name() + " account " + mattsonAccount.getId() + " - balance with overdraft limit = " + mattsonAccount.getBalance());
        mattsonAccount.getStatement().forEach(statement -> {
            System.out.println(statement.getType() + " - " + statement.getAmount() + " - " + statement.getDate());
        });
    }

    private static void invalidDepositNegative() {
        System.out.println("----------------");
        System.out.println("Invalid deposit");

        try {
            Client luccy = Client.pf("Luccy", "425.989.268-12");
            BankAccount luccyAccount = new CheckingAccount(luccy);
            luccyAccount.deposit(new Amount(new BigDecimal("-100")));
        } catch (InvalidAmountException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void invalidWithdrawNegative() {
        System.out.println("----------------");
        System.out.println("Invalid withdraw");

        try {
            Client luccy = Client.pf("Luccy", "425.989.268-12");
            BankAccount luccyAccount = new CheckingAccount(luccy);
            luccyAccount.withdraw(new Amount(new BigDecimal("-100")));
        } catch (InvalidAmountException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void invalidWithdrawExceeds() {
        System.out.println("----------------");
        System.out.println("Invalid withdraw exceeds");

        try {
            Client mattson = Client.pf("Mattson", "484.321.598-44");
            BankAccount mattsonAccount = new SavingAccount(mattson);
            mattsonAccount.deposit(new Amount(new BigDecimal("50")));
            mattsonAccount.withdraw(new Amount(new BigDecimal("300")));
        } catch (InvalidWithdrawAmountException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void invalidTransferExceeds() {
        System.out.println("----------------");
        System.out.println("Invalid transfer exceeds");

        try {
            Client mattson = Client.pf("Mattson", "484.321.598-44");
            BankAccount mattsonAccount = new SavingAccount(mattson);

            Client luccy = Client.pf("Luccy", "425.989.268-12");
            BankAccount luccyAccount = new SavingAccount(luccy);
            luccyAccount.deposit(new Amount(new BigDecimal("50")));

            luccyAccount.transfer(mattsonAccount, new Amount(new BigDecimal("100")));
        } catch (InvalidTransferException ex) {
            System.out.println(ex.getMessage());
        }
    }

}