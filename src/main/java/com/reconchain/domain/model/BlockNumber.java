package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

public record BlockNumber(long value) {

    public BlockNumber {

        if (value < 0) {
            throw new InvalidDomainException(
                    "Block number cannot be negative"
            );
        }
    }
}