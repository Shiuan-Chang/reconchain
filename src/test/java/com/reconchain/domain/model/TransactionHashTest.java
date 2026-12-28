package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionHashTest {

    private static final String VALID_HASH =
            "0x" + "a".repeat(64);

    @Test
    void shouldAcceptValidHash() {

        TransactionHash hash =
                new TransactionHash(VALID_HASH);

        assertEquals(VALID_HASH, hash.value());
    }

    @Test
    void shouldNormalizeHashToLowerCase() {

        String upperCaseHash =
                "0x" + "A".repeat(64);

        TransactionHash hash =
                new TransactionHash(upperCaseHash);

        assertEquals(VALID_HASH, hash.value());
    }

    @Test
    void shouldRejectNullHash() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransactionHash(null)
        );
    }

    @Test
    void shouldRejectEmptyHash() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransactionHash("")
        );
    }

    @Test
    void shouldRejectHashWithoutPrefix() {

        String invalidHash = "a".repeat(64);

        assertThrows(
                InvalidDomainException.class,
                () -> new TransactionHash(invalidHash)
        );
    }

    @Test
    void shouldRejectNonHexCharacters() {

        String invalidHash =
                "0x" + "a".repeat(63) + "g";

        assertThrows(
                InvalidDomainException.class,
                () -> new TransactionHash(invalidHash)
        );
    }

    @Test
    void shouldRejectHashTooShort() {

        String invalidHash =
                "0x" + "a".repeat(63);

        assertThrows(
                InvalidDomainException.class,
                () -> new TransactionHash(invalidHash)
        );
    }

    @Test
    void shouldRejectHashTooLong() {

        String invalidHash =
                "0x" + "a".repeat(65);

        assertThrows(
                InvalidDomainException.class,
                () -> new TransactionHash(invalidHash)
        );
    }

    @Test
    void shouldBeEqualAfterNormalization() {

        TransactionHash hash1 = new TransactionHash(
                "0x" + "a".repeat(64)
        );

        TransactionHash hash2 = new TransactionHash(
                "0x" + "A".repeat(64)
        );

        assertEquals(hash1, hash2);

        assertEquals(
                hash1.hashCode(),
                hash2.hashCode()
        );
    }
}