package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class TokenAmountTest {

    @Test
    void shouldCreateValidTokenAmount() {

        BigInteger rawAmount = new BigInteger("1000000");

        TokenAmount amount = new TokenAmount(rawAmount);

        assertEquals(rawAmount, amount.rawAmount());
    }

    @Test
    void shouldRejectNullAmount() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TokenAmount(null)
        );
    }

    @Test
    void shouldRejectNegativeAmount() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TokenAmount(
                        new BigInteger("-1")
                )
        );
    }

    @Test
    void shouldAcceptZeroAmount() {

        TokenAmount amount = new TokenAmount(
                BigInteger.ZERO
        );

        assertEquals(
                BigInteger.ZERO,
                amount.rawAmount()
        );
    }

    @Test
    void shouldAcceptLargeAmount() {

        BigInteger largeAmount = new BigInteger(
                "1000000000000000000000000000000"
        );

        TokenAmount amount = new TokenAmount(largeAmount);

        assertEquals(
                largeAmount,
                amount.rawAmount()
        );
    }

    @Test
    void shouldConvertUsdcAmount() {

        TokenAmount amount = new TokenAmount(
                new BigInteger("1000000")
        );

        BigDecimal result = amount.toDecimal(6);

        assertEquals(
                new BigDecimal("1.000000"),
                result
        );
    }

    @Test
    void shouldConvertFractionalAmount() {

        TokenAmount amount = new TokenAmount(
                new BigInteger("1234567")
        );

        BigDecimal result = amount.toDecimal(6);

        assertEquals(
                new BigDecimal("1.234567"),
                result
        );
    }

    @Test
    void shouldConvertSmallestUnit() {

        TokenAmount amount = new TokenAmount(
                BigInteger.ONE
        );

        BigDecimal result = amount.toDecimal(6);

        assertEquals(
                new BigDecimal("0.000001"),
                result
        );
    }

    @Test
    void shouldConvertWithZeroDecimals() {

        TokenAmount amount = new TokenAmount(
                new BigInteger("100")
        );

        BigDecimal result = amount.toDecimal(0);

        assertEquals(
                new BigDecimal("100"),
                result
        );
    }

    @Test
    void shouldConvertWith255Decimals() {

        TokenAmount amount = new TokenAmount(
                BigInteger.ONE
        );

        BigDecimal result = amount.toDecimal(255);

        assertEquals(
                new BigDecimal("1E-255"),
                result
        );
    }

    @Test
    void shouldRejectNegativeDecimals() {

        TokenAmount amount = new TokenAmount(
                BigInteger.ONE
        );

        assertThrows(
                InvalidDomainException.class,
                () -> amount.toDecimal(-1)
        );
    }

    @Test
    void shouldRejectDecimalsAbove255() {

        TokenAmount amount = new TokenAmount(
                BigInteger.ONE
        );

        assertThrows(
                InvalidDomainException.class,
                () -> amount.toDecimal(256)
        );
    }

    @Test
    void shouldBeEqualWhenAmountsAreSame() {

        TokenAmount amount1 = new TokenAmount(
                new BigInteger("1000000")
        );

        TokenAmount amount2 = new TokenAmount(
                new BigInteger("1000000")
        );

        assertEquals(amount1, amount2);

        assertEquals(
                amount1.hashCode(),
                amount2.hashCode()
        );
    }

    @Test
    void shouldNotBeEqualWhenAmountsAreDifferent() {

        TokenAmount amount1 = new TokenAmount(
                new BigInteger("1000000")
        );

        TokenAmount amount2 = new TokenAmount(
                new BigInteger("2000000")
        );

        assertNotEquals(amount1, amount2);
    }


}