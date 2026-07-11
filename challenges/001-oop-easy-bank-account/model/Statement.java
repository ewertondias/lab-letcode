package model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Statement {

    private OperationTypeEnum type;
    private BigDecimal amount;
    private LocalDateTime date;

    public Statement(OperationTypeEnum type, BigDecimal amount) {
        this.type = type;
        this.amount = amount;
        this.date = LocalDateTime.now();
    }

    public OperationTypeEnum getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

}