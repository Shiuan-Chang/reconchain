package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;

import java.util.UUID;

public final class Wallet {

    private final UUID id;
    private final long chainId;
    private final WalletAddress address;
    private final String name;

    public Wallet(
            UUID id,
            long chainId,
            WalletAddress address,
            String name
    ) {

        if (id == null) {
            throw new InvalidDomainException(
                    "Wallet ID cannot be null"
            );
        }

        if (chainId <= 0) {
            throw new InvalidDomainException(
                    "Chain ID must be positive"
            );
        }

        if (address == null) {
            throw new InvalidDomainException(
                    "Wallet address cannot be null"
            );
        }

        if (name == null || name.isBlank()) {
            throw new InvalidDomainException(
                    "Wallet name cannot be blank"
            );
        }

        this.id = id;
        this.chainId = chainId;
        this.address = address;
        this.name = name;
    }

    public UUID id() {
        return id;
    }

    public long chainId() {
        return chainId;
    }

    public WalletAddress address() {
        return address;
    }

    public String name() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Wallet other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}