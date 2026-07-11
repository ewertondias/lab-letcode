package model;

import java.math.BigDecimal;

public class SavingAccount extends BankAccount {

    private static final BigDecimal INTEREST_RATE = BigDecimal.valueOf(0.05);

    private BigDecimal yield = BigDecimal.ZERO;

    public SavingAccount(Client holder) {
        super(holder);
    }

    @Override
    public void deposit(Amount amount) {
        this.yield = this.yield.add(amount.value().multiply(INTEREST_RATE));

        this.balance = this.balance.add(amount.value().add(yield));

        this.registerOperation(OperationTypeEnum.DEPOSIT, amount.value());
        this.registerOperation(OperationTypeEnum.YIELD, this.yield);
    }

}