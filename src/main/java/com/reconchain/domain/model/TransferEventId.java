package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

public record TransferEventId(
        long chainId,
        TransactionHash transactionHash,
        LogIndex logIndex
) {

    public TransferEventId {

        if (chainId <= 0) {
            throw new InvalidDomainException(
                    "Chain ID must be positive"
            );
        }

        if (transactionHash == null) {
            throw new InvalidDomainException(
                    "Transaction hash cannot be null"
            );
        }

        if (logIndex == null) {
            throw new InvalidDomainException(
                    "Log index cannot be null"
            );
        }
    }
}