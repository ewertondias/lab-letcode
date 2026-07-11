// Interface de saque
public interface WithdrawPolicy {

    void ensureCanWithdraw(BigDecimal currentBalance, BigDecimal amount);

}