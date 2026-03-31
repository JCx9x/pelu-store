package com.pelustore.product.domain.model;

import com.pelustore.common.domain.exception.BusinessRuleViolationException;

import java.math.BigDecimal;

public record Money(BigDecimal amount, String currency) {

    public Money {
        if (amount == null) throw new BusinessRuleViolationException("El importe no puede ser nulo");
        if (amount.compareTo(BigDecimal.ZERO) < 0) throw new BusinessRuleViolationException("El importe no puede ser negativo");
        if (currency == null || currency.isBlank()) throw new BusinessRuleViolationException("La moneda es obligatoria");
    }

    public static Money of(BigDecimal amount, String currency) {
        return new Money(amount, currency);
    }

    public static Money ofEuros(BigDecimal amount) {
        return new Money(amount, "EUR");
    }

    public Money add(Money other) {
        if (!this.currency.equals(other.currency)) {
            throw new BusinessRuleViolationException("No se pueden sumar importes en monedas distintas");
        }
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public boolean isPositive() {
        return amount.compareTo(BigDecimal.ZERO) > 0;
    }
}
