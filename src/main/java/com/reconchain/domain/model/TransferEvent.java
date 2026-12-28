package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

public record TransferEvent(
        TransferEventId id,
        WalletAddress from,
        WalletAddress to,
        Token token,
        TokenAmount amount,
        BlockInfo blockInfo
) {

    public TransferEvent {

        if (id == null) {
            throw new InvalidDomainException(
                    "Transfer event ID cannot be null"
            );
        }

        if (from == null) {
            throw new InvalidDomainException(
                    "Sender address cannot be null"
            );
        }

        if (to == null) {
            throw new InvalidDomainException(
                    "Receiver address cannot be null"
            );
        }

        if (token == null) {
            throw new InvalidDomainException(
                    "Token cannot be null"
            );
        }

        if (amount == null) {
            throw new InvalidDomainException(
                    "Transfer amount cannot be null"
            );
        }

        if (blockInfo == null) {
            throw new InvalidDomainException(
                    "Block info cannot be null"
            );
        }

        if (id.chainId() != token.chainId()) {
            throw new InvalidDomainException(
                    "Transfer event and token must be on the same chain"
            );
        }

        if (amount.rawAmount().bitLength() > 256) {
            throw new InvalidDomainException(
                    "Transfer amount exceeds uint256 range"
            );
        }
    }
}