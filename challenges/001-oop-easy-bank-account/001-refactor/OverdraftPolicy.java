// Implementacao de saque com limite de cheque especial
public final class OverdraftPolicy implements WithdrawalPolicy {

    private final BigDecimal limit;

    public OverdraftPolicy(BigDecimal limit) {
        this.limit = limit;
    }

    @Override
    public void ensureCanWithdraw(BigDecimal currentBalance, BigDecimal amount) {
        BigDecimal resultingBalance = currentBalance.subtract(amount);

        if (resultingBalance.negate().compareTo(limit) > 0) {
            throw new OverdraftLimitExceededException("Overdraft limit exceeded");
        }
    }

}