package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

public record LogIndex(int value) {

    public LogIndex {

        if (value < 0) {
            throw new InvalidDomainException(
                    "Log index cannot be negative"
            );
        }
    }
}