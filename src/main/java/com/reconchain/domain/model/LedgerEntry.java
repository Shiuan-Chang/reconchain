package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

import java.time.Instant;
import java.util.UUID;

public final class LedgerEntry {

    private final UUID id;
    private final Wallet wallet;
    private final Token token;
    private final TokenAmount amount;
    private final TransferDirection direction;
    private final String reference;
    private final Instant occurredAt;

    public LedgerEntry(
            UUID id,
            Wallet wallet,
            Token token,
            TokenAmount amount,
            TransferDirection direction,
            String reference,
            Instant occurredAt
    ) {

        if (id == null) {
            throw new InvalidDomainException(
                    "Ledger entry ID cannot be null"
            );
        }

        if (wallet == null) {
            throw new InvalidDomainException(
                    "Wallet cannot be null"
            );
        }

        if (token == null) {
            throw new InvalidDomainException(
                    "Token cannot be null"
            );
        }

        if (amount == null) {
            throw new InvalidDomainException(
                    "Amount cannot be null"
            );
        }

        if (direction == null) {
            throw new InvalidDomainException(
                    "Transfer direction cannot be null"
            );
        }

        if (reference == null || reference.isBlank()) {
            throw new InvalidDomainException(
                    "Reference cannot be blank"
            );
        }

        if (occurredAt == null) {
            throw new InvalidDomainException(
                    "Occurred time cannot be null"
            );
        }

        if (wallet.chainId() != token.chainId()) {
            throw new InvalidDomainException(
                    "Wallet and token must be on the same chain"
            );
        }

        if (amount.rawAmount().signum() <= 0) {
            throw new InvalidDomainException(
                    "Ledger entry amount must be positive"
            );
        }

        this.id = id;
        this.wallet = wallet;
        this.token = token;
        this.amount = amount;
        this.direction = direction;
        this.reference = reference;
        this.occurredAt = occurredAt;
    }

    public UUID id() {
        return id;
    }

    public Wallet wallet() {
        return wallet;
    }

    public Token token() {
        return token;
    }

    public TokenAmount amount() {
        return amount;
    }

    public TransferDirection direction() {
        return direction;
    }

    public String reference() {
        return reference;
    }

    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof LedgerEntry other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}