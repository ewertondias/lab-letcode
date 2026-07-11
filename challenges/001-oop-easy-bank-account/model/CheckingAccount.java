package model;

import model.Client;
import exception.OverdraftLimitExceededException;
import exception.InvalidWithdrawAmountException;

import java.math.BigDecimal;

public class CheckingAccount extends BankAccount {

    private BigDecimal overdraftLimit = BigDecimal.valueOf(500);

    public CheckingAccount(Client holder) {
        super(holder);
    }

    @Override
    public void withdraw(Amount amount) {
        if (this.overdraftLimit.compareTo(BigDecimal.ZERO) <= 0 || amount.value().compareTo(this.overdraftLimit) > 0) {
            throw new OverdraftLimitExceededException("Overdraft limit exceeded");
        }

        BigDecimal overBalance = this.balance.subtract(amount.value());
        if (overBalance.compareTo(BigDecimal.ZERO) <= 0) {
            this.balance = overBalance;
            this.registerOperation(OperationTypeEnum.WITHDRAW, amount.value());

            return;
        }

        this.balance = this.balance.subtract(amount.value());
        this.registerOperation(OperationTypeEnum.WITHDRAW, amount.value());
    }

}