// Implementacao de saque sem limite
public final class NoOverdraftPolicy implements WithdrawalPolicy {

    @Override
    public void ensureCanWithdraw(BigDecimal currentBalance, BigDecimal amount) {
        if (amount.compareTo(currentBalance) > 0) {
            throw new InvalidWithdrawalException("Amount exceeds balance");
        }
    }

}