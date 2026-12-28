package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

public record Token(
        long chainId,
        WalletAddress contractAddress,
        String symbol,
        int decimals
) {

    public Token {

        if (chainId <= 0) {
            throw new InvalidDomainException(
                    "Chain ID must be positive"
            );
        }

        if (contractAddress == null) {
            throw new InvalidDomainException(
                    "Contract address cannot be null"
            );
        }

        if (symbol == null || symbol.isBlank()) {
            throw new InvalidDomainException(
                    "Token symbol cannot be blank"
            );
        }

        if (decimals < 0 || decimals > 255) {
            throw new InvalidDomainException(
                    "Invalid token decimals"
            );
        }
    }
}