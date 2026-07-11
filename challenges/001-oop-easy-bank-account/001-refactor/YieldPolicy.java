// Interface de deposito com rendimento
public interface YieldPolicy {

    BigDecimal yieldFor(BigDecimal amount);

}