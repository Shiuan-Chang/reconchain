package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

import java.time.Instant;

public record BlockInfo(
        BlockNumber number,
        BlockHash hash,
        Instant timestamp
) {

    public BlockInfo {

        if (number == null) {
            throw new InvalidDomainException(
                    "Block number cannot be null"
            );
        }

        if (hash == null) {
            throw new InvalidDomainException(
                    "Block hash cannot be null"
            );
        }

        if (timestamp == null) {
            throw new InvalidDomainException(
                    "Block timestamp cannot be null"
            );
        }
    }
}