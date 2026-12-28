package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WalletAddressTest {
    @Test
    void shouldAcceptValidAddress() {

        // Arrange
        String value =
                "0x1234567890abcdef1234567890abcdef12345678";

        // Act
        WalletAddress address = new WalletAddress(value);

        // Assert
        assertEquals(value, address.value());
    }

    @Test
    void shouldNormalizeAddressToLowerCase() {

        // Arrange
        String value =
                "0x1234567890ABCDEF1234567890ABCDEF12345678";

        String expected =
                "0x1234567890abcdef1234567890abcdef12345678";

        // Act
        WalletAddress address = new WalletAddress(value);

        // Assert
        assertEquals(expected, address.value());
    }

    @Test
    void shouldRejectNullAddress() {

        assertThrows(
                InvalidDomainException.class,
                () -> new WalletAddress(null)
        );
    }

    @Test
    void shouldRejectEmptyAddress() {

        assertThrows(
                InvalidDomainException.class,
                () -> new WalletAddress("")
        );
    }

    @Test
    void shouldRejectAddressWithoutPrefix() {

        String value = "1234567890abcdef1234567890abcdef12345678";

        assertThrows(
                InvalidDomainException.class,
                () -> new WalletAddress(value)
        );
    }

    @Test
    void shouldRejectNonHexCharacters() {

        String value = "0x1234567890abcdef1234567890abcdef1234567g";

        assertThrows(
                InvalidDomainException.class,
                () -> new WalletAddress(value)
        );
    }

    @Test
    void shouldRejectAddressTooShort() {

        String value = "0x" + "a".repeat(39);

        assertThrows(
                InvalidDomainException.class,
                () -> new WalletAddress(value)
        );
    }

    @Test
    void shouldRejectAddressTooLong() {

        String value = "0x" + "a".repeat(41);

        assertThrows(
                InvalidDomainException.class,
                () -> new WalletAddress(value)
        );
    }

}