package model;

import java.util.List;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

import exception.InvalidWithdrawAmountException;
import exception.InvalidTransferException;

public abstract class BankAccount {

    private UUID id;
    private Client holder;
    protected BigDecimal balance = BigDecimal.ZERO;
    private List<Statement> statement;

    public BankAccount(Client holder) {
        this.id = UUID.randomUUID();
        this.holder = holder;
        this.statement = new ArrayList<>();
    }

    public UUID getId() {
        return id;
    }

    public void deposit(Amount amount) {
        this.balance = balance.add(amount.value());

        this.registerOperation(OperationTypeEnum.DEPOSIT, amount.value());
    }

    public void withdraw(Amount amount) {
        if (amount.value().compareTo(balance) > 0) {
            throw new InvalidWithdrawAmountException("Amount exceeds balance");
        }

        this.balance = balance.subtract(amount.value());

        this.registerOperation(OperationTypeEnum.WITHDRAW, amount.value());
    }

    public void transfer(BankAccount destination, Amount amount) {
        if (amount.value().compareTo(balance) > 0) {
            throw new InvalidTransferException("Amount exceeds balance");
        }

        this.balance = balance.subtract(amount.value());

        destination.deposit(amount);

        this.registerOperation(OperationTypeEnum.TRANSFER, amount.value());
    }

    public BigDecimal getBalance() {
        return this.balance;
    }

    public List<Statement> getStatement() {
        return statement;
    }

    protected void registerOperation(OperationTypeEnum type, BigDecimal amount) {
        Statement statement = new Statement(type, amount);

        this.statement.add(statement);
    }

}