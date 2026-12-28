package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class LedgerEntryTest {

    private static final long CHAIN_ID = 11155111L;

    private static final Wallet WALLET = new Wallet(
            UUID.randomUUID(),
            CHAIN_ID,
            new WalletAddress(
                    "0x1234567890123456789012345678901234567890"
            ),
            "Main Wallet"
    );

    private static final Token TOKEN = new Token(
            CHAIN_ID,
            new WalletAddress(
                    "0x1111111111111111111111111111111111111111"
            ),
            "USDC",
            6
    );

    private static final TokenAmount AMOUNT =
            new TokenAmount(new BigInteger("1000000"));

    private static final TransferDirection DIRECTION =
            TransferDirection.values()[0];

    private static final String REFERENCE = "REF-001";

    private static final Instant OCCURRED_AT =
            Instant.parse("2026-12-28T10:00:00Z");

    @Test
    void shouldCreateValidLedgerEntry() {

        UUID id = UUID.randomUUID();

        LedgerEntry entry = new LedgerEntry(
                id,
                WALLET,
                TOKEN,
                AMOUNT,
                DIRECTION,
                REFERENCE,
                OCCURRED_AT
        );

        assertEquals(id, entry.id());
        assertEquals(WALLET, entry.wallet());
        assertEquals(TOKEN, entry.token());
        assertEquals(AMOUNT, entry.amount());
        assertEquals(DIRECTION, entry.direction());
        assertEquals(REFERENCE, entry.reference());
        assertEquals(OCCURRED_AT, entry.occurredAt());
    }

    @Test
    void shouldRejectNullId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        null, WALLET, TOKEN, AMOUNT,
                        DIRECTION, REFERENCE, OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectNullWallet() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(), null, TOKEN, AMOUNT,
                        DIRECTION, REFERENCE, OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectNullToken() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(), WALLET, null, AMOUNT,
                        DIRECTION, REFERENCE, OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectNullAmount() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(), WALLET, TOKEN, null,
                        DIRECTION, REFERENCE, OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectNullDirection() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(), WALLET, TOKEN, AMOUNT,
                        null, REFERENCE, OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectNullReference() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(), WALLET, TOKEN, AMOUNT,
                        DIRECTION, null, OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectEmptyReference() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(), WALLET, TOKEN, AMOUNT,
                        DIRECTION, "", OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectBlankReference() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(), WALLET, TOKEN, AMOUNT,
                        DIRECTION, "   ", OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectNullOccurredAt() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(), WALLET, TOKEN, AMOUNT,
                        DIRECTION, REFERENCE, null
                )
        );
    }

    @Test
    void shouldRejectDifferentChainIds() {

        Token differentChainToken = new Token(
                1L,
                TOKEN.contractAddress(),
                "USDC",
                6
        );

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(),
                        WALLET,
                        differentChainToken,
                        AMOUNT,
                        DIRECTION,
                        REFERENCE,
                        OCCURRED_AT
                )
        );
    }

    @Test
    void shouldRejectZeroAmount() {

        TokenAmount zeroAmount = new TokenAmount(
                BigInteger.ZERO
        );

        assertThrows(
                InvalidDomainException.class,
                () -> new LedgerEntry(
                        UUID.randomUUID(),
                        WALLET,
                        TOKEN,
                        zeroAmount,
                        DIRECTION,
                        REFERENCE,
                        OCCURRED_AT
                )
        );
    }

    @Test
    void shouldBeEqualWhenIdsAreSame() {

        UUID id = UUID.randomUUID();

        LedgerEntry entry1 = new LedgerEntry(
                id, WALLET, TOKEN, AMOUNT,
                DIRECTION, "REF-001", OCCURRED_AT
        );

        LedgerEntry entry2 = new LedgerEntry(
                id, WALLET, TOKEN, AMOUNT,
                DIRECTION, "REF-002", OCCURRED_AT
        );

        assertEquals(entry1, entry2);
    }

    @Test
    void shouldNotBeEqualWhenIdsAreDifferent() {

        LedgerEntry entry1 = new LedgerEntry(
                UUID.randomUUID(), WALLET, TOKEN, AMOUNT,
                DIRECTION, REFERENCE, OCCURRED_AT
        );

        LedgerEntry entry2 = new LedgerEntry(
                UUID.randomUUID(), WALLET, TOKEN, AMOUNT,
                DIRECTION, REFERENCE, OCCURRED_AT
        );

        assertNotEquals(entry1, entry2);
    }

    @Test
    void shouldHaveSameHashCodeWhenIdsAreSame() {

        UUID id = UUID.randomUUID();

        LedgerEntry entry1 = new LedgerEntry(
                id, WALLET, TOKEN, AMOUNT,
                DIRECTION, "REF-001", OCCURRED_AT
        );

        LedgerEntry entry2 = new LedgerEntry(
                id, WALLET, TOKEN, AMOUNT,
                DIRECTION, "REF-002", OCCURRED_AT
        );

        assertEquals(
                entry1.hashCode(),
                entry2.hashCode()
        );
    }


}