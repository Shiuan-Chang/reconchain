
package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

import java.util.Locale;
import java.util.regex.Pattern;

public record TransactionHash(String value) {

    private static final Pattern HASH_PATTERN =
            Pattern.compile("^0x[0-9a-fA-F]{64}$");

    public TransactionHash {

        if (value == null) {
            throw new InvalidDomainException(
                    "Transaction hash cannot be null"
            );
        }

        if (!HASH_PATTERN.matcher(value).matches()) {
            throw new InvalidDomainException(
                    "Invalid transaction hash format"
            );
        }

        value = value.toLowerCase(Locale.ROOT);
    }
}
