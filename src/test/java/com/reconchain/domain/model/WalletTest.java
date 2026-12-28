package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class WalletTest {

    private static final long CHAIN_ID = 11155111L;

    private static final WalletAddress ADDRESS =
            new WalletAddress(
                    "0x1234567890123456789012345678901234567890"
            );

    @Test
    void shouldCreateValidWallet() {

        UUID id = UUID.randomUUID();

        Wallet wallet = new Wallet(
                id,
                CHAIN_ID,
                ADDRESS,
                "Main Wallet"
        );

        assertEquals(id, wallet.id());
        assertEquals(CHAIN_ID, wallet.chainId());
        assertEquals(ADDRESS, wallet.address());
        assertEquals("Main Wallet", wallet.name());
    }

    @Test
    void shouldRejectNullId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Wallet(
                        null,
                        CHAIN_ID,
                        ADDRESS,
                        "Main Wallet"
                )
        );
    }

    @Test
    void shouldRejectZeroChainId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Wallet(
                        UUID.randomUUID(),
                        0,
                        ADDRESS,
                        "Main Wallet"
                )
        );
    }

    @Test
    void shouldRejectNegativeChainId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Wallet(
                        UUID.randomUUID(),
                        -1,
                        ADDRESS,
                        "Main Wallet"
                )
        );
    }

    @Test
    void shouldRejectNullAddress() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Wallet(
                        UUID.randomUUID(),
                        CHAIN_ID,
                        null,
                        "Main Wallet"
                )
        );
    }

    @Test
    void shouldRejectNullName() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Wallet(
                        UUID.randomUUID(),
                        CHAIN_ID,
                        ADDRESS,
                        null
                )
        );
    }

    @Test
    void shouldRejectEmptyName() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Wallet(
                        UUID.randomUUID(),
                        CHAIN_ID,
                        ADDRESS,
                        ""
                )
        );
    }

    @Test
    void shouldRejectBlankName() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Wallet(
                        UUID.randomUUID(),
                        CHAIN_ID,
                        ADDRESS,
                        "   "
                )
        );
    }

    @Test
    void shouldBeEqualWhenIdsAreSame() {

        UUID id = UUID.randomUUID();

        Wallet wallet1 = new Wallet(
                id, CHAIN_ID, ADDRESS, "Wallet A"
        );

        Wallet wallet2 = new Wallet(
                id, CHAIN_ID, ADDRESS, "Wallet B"
        );

        assertEquals(wallet1, wallet2);
    }

    @Test
    void shouldNotBeEqualWhenIdsAreDifferent() {

        Wallet wallet1 = new Wallet(
                UUID.randomUUID(),
                CHAIN_ID,
                ADDRESS,
                "Main Wallet"
        );

        Wallet wallet2 = new Wallet(
                UUID.randomUUID(),
                CHAIN_ID,
                ADDRESS,
                "Main Wallet"
        );

        assertNotEquals(wallet1, wallet2);
    }

    @Test
    void shouldHaveSameHashCodeWhenIdsAreSame() {

        UUID id = UUID.randomUUID();

        Wallet wallet1 = new Wallet(
                id, CHAIN_ID, ADDRESS, "Wallet A"
        );

        Wallet wallet2 = new Wallet(
                id, CHAIN_ID, ADDRESS, "Wallet B"
        );

        assertEquals(
                wallet1.hashCode(),
                wallet2.hashCode()
        );
    }
}