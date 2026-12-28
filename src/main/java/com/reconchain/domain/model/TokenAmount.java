package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

import java.math.BigInteger;
import java.math.BigDecimal;

public record TokenAmount(BigInteger rawAmount) {

    public TokenAmount {

        if (rawAmount == null) {
            throw new InvalidDomainException(
                    "Token amount cannot be null"
            );
        }

        if (rawAmount.signum() < 0) {
            throw new InvalidDomainException(
                    "Token amount cannot be negative"
            );
        }
    }

    public BigDecimal toDecimal(int decimals) {

        if (decimals < 0 || decimals > 255) {
            throw new InvalidDomainException(
                    "Invalid token decimals"
            );
        }

        return new BigDecimal(rawAmount, decimals);
    }
}