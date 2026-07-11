package model;

import exception.InvalidAmountException;

import java.math.BigDecimal;

public record Amount(BigDecimal value) {

    public Amount {
        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Invalid deposit amount");
        }
    }

}