package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TokenTest {

    private static final long CHAIN_ID = 11155111L;

    private static final WalletAddress CONTRACT_ADDRESS =
            new WalletAddress(
                    "0x1234567890123456789012345678901234567890"
            );

    @Test
    void shouldCreateValidToken() {

        Token token = new Token(
                CHAIN_ID,
                CONTRACT_ADDRESS,
                "USDC",
                6
        );

        assertEquals(CHAIN_ID, token.chainId());
        assertEquals(CONTRACT_ADDRESS, token.contractAddress());
        assertEquals("USDC", token.symbol());
        assertEquals(6, token.decimals());
    }

    @Test
    void shouldRejectZeroChainId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Token(
                        0, CONTRACT_ADDRESS, "USDC", 6
                )
        );
    }

    @Test
    void shouldRejectNegativeChainId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Token(
                        -1, CONTRACT_ADDRESS, "USDC", 6
                )
        );
    }

    @Test
    void shouldRejectNullContractAddress() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Token(
                        CHAIN_ID, null, "USDC", 6
                )
        );
    }

    @Test
    void shouldRejectNullSymbol() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Token(
                        CHAIN_ID, CONTRACT_ADDRESS, null, 6
                )
        );
    }

    @Test
    void shouldRejectEmptySymbol() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Token(
                        CHAIN_ID, CONTRACT_ADDRESS, "", 6
                )
        );
    }

    @Test
    void shouldRejectBlankSymbol() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Token(
                        CHAIN_ID, CONTRACT_ADDRESS, "   ", 6
                )
        );
    }

    @Test
    void shouldRejectNegativeDecimals() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Token(
                        CHAIN_ID, CONTRACT_ADDRESS, "USDC", -1
                )
        );
    }

    @Test
    void shouldRejectDecimalsAbove255() {

        assertThrows(
                InvalidDomainException.class,
                () -> new Token(
                        CHAIN_ID, CONTRACT_ADDRESS, "USDC", 256
                )
        );
    }

    @Test
    void shouldAcceptZeroDecimals() {

        Token token = new Token(
                CHAIN_ID, CONTRACT_ADDRESS, "TEST", 0
        );

        assertEquals(0, token.decimals());
    }

    @Test
    void shouldAccept255Decimals() {

        Token token = new Token(
                CHAIN_ID, CONTRACT_ADDRESS, "TEST", 255
        );

        assertEquals(255, token.decimals());
    }

    @Test
    void shouldBeEqualWhenAllFieldsAreSame() {

        Token token1 = new Token(
                CHAIN_ID, CONTRACT_ADDRESS, "USDC", 6
        );

        Token token2 = new Token(
                CHAIN_ID, CONTRACT_ADDRESS, "USDC", 6
        );

        assertEquals(token1, token2);
        assertEquals(token1.hashCode(), token2.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenChainIdsAreDifferent() {

        Token token1 = new Token(
                CHAIN_ID, CONTRACT_ADDRESS, "USDC", 6
        );

        Token token2 = new Token(
                1L, CONTRACT_ADDRESS, "USDC", 6
        );

        assertNotEquals(token1, token2);
    }


}