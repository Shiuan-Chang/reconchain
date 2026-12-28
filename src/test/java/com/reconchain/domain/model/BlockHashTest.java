package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BlockHashTest {

    private static final String VALID_HASH =
            "0x" + "b".repeat(64);

    @Test
    void shouldAcceptValidHash() {

        BlockHash hash = new BlockHash(VALID_HASH);

        assertEquals(VALID_HASH, hash.value());
    }

    @Test
    void shouldNormalizeHashToLowerCase() {

        String upperCaseHash =
                "0x" + "B".repeat(64);

        BlockHash hash = new BlockHash(upperCaseHash);

        assertEquals(VALID_HASH, hash.value());
    }

    @Test
    void shouldRejectNullHash() {

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockHash(null)
        );
    }

    @Test
    void shouldRejectEmptyHash() {

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockHash("")
        );
    }

    @Test
    void shouldRejectHashWithoutPrefix() {

        String invalidHash = "b".repeat(64);

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockHash(invalidHash)
        );
    }

    @Test
    void shouldRejectNonHexCharacters() {

        String invalidHash =
                "0x" + "b".repeat(63) + "g";

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockHash(invalidHash)
        );
    }

    @Test
    void shouldRejectHashTooShort() {

        String invalidHash =
                "0x" + "b".repeat(63);

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockHash(invalidHash)
        );
    }

    @Test
    void shouldRejectHashTooLong() {

        String invalidHash =
                "0x" + "b".repeat(65);

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockHash(invalidHash)
        );
    }

    @Test
    void shouldBeEqualAfterNormalization() {

        BlockHash hash1 = new BlockHash(
                "0x" + "b".repeat(64)
        );

        BlockHash hash2 = new BlockHash(
                "0x" + "B".repeat(64)
        );

        assertEquals(hash1, hash2);

        assertEquals(
                hash1.hashCode(),
                hash2.hashCode()
        );
    }
}