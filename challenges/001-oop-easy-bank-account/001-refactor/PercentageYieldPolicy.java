// Implementacao de deposito com rendimento percentual
public final class PercentageYieldPolicy implements YieldPolicy {

    private final BigDecimal rate;

    public PercentageYieldPolicy(BigDecimal rate) {
        this.rate = rate;
    }

    @Override
    public BigDecimal yieldFor(BigDecimal depositAmount) {
        return depositAmount.multiply(rate);
    }


}