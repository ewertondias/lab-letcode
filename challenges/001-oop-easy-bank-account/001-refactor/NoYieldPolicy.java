// Implementacao de deposito sem rendimento
public final class NoYieldPolicy implements YieldPolicy {

    @Override
    public BigDecimal yieldFor(BigDecimal amount) {
        return BigDecimal.ZERO;
    }


}