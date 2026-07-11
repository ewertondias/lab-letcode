public final class Account {

    private final UUID id = UUID.randomUUID();
    private final Client holder;
    private final WithdrawalPolicy withdrawalPolicy;
    private final YieldPolicy yieldPolicy;
    private final List<Statement> statement = new ArrayList<>();
    private BigDecimal balance = BigDecimal.ZERO;

    public Account(Client holder, WithdrawalPolicy withdrawalPolicy, YieldPolicy yieldPolicy) {
        this.holder = holder;
        this.withdrawalPolicy = withdrawalPolicy;
        this.yieldPolicy = yieldPolicy;
    }

    // Factory criacao de conta corrente com limite de cheque especial
    public static Account checking(Client holder) {
        return new Account(holder, new OverdraftPolicy(BigDecimal.valueOf(500)), new NoYieldPolicy());
    }

    // Factory criacao de conta poupanca com rendimento
    public static Account saving(Client holder) {
        return new Account(holder, new NoOverdraftPolicy(), new PercentageYieldPolicy(BigDecimal.valueOf(0.05)));
    }

    public void deposit(Amount amount) {
        BigDecimal yield = yieldPolicy.yieldFor(amount.value());
        balance = balance.add(amount.value()).add(yield);
        registerOperation(OperationTypeEnum.DEPOSIT, amount.value());

        if (yield.compareTo(BigDecimal.ZERO) > 0) {
            registerOperation(OperationTypeEnum.YIELD, yield);
        }
    }
    public void withdraw(Amount amount) {
        withdrawalPolicy.ensureCanWithdraw(balance, amount.value());
        balance = balance.subtract(amount.value());
        registerOperation(OperationTypeEnum.WITHDRAW, amount.value());
    }

    public void transfer(Account destination, Amount amount) {
        withdrawalPolicy.ensureCanWithdraw(balance, amount.value());
        balance = balance.subtract(amount.value());
        registerOperation(OperationTypeEnum.TRANSFER, amount.value());
        destination.deposit(amount);
    }

    private void registerOperation(OperationTypeEnum type, BigDecimal amount) {
        statement.add(new Statement(type, amount));
    }

}