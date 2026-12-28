package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class BlockInfoTest {

    private static final BlockNumber NUMBER =
            new BlockNumber(1000L);

    private static final BlockHash HASH =
            new BlockHash("0x" + "b".repeat(64));

    private static final Instant TIMESTAMP =
            Instant.parse("2026-12-28T10:00:00Z");

    @Test
    void shouldCreateValidBlockInfo() {

        BlockInfo blockInfo = new BlockInfo(
                NUMBER, HASH, TIMESTAMP
        );

        assertEquals(NUMBER, blockInfo.number());
        assertEquals(HASH, blockInfo.hash());
        assertEquals(TIMESTAMP, blockInfo.timestamp());
    }

    @Test
    void shouldRejectNullBlockNumber() {

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockInfo(
                        null, HASH, TIMESTAMP
                )
        );
    }

    @Test
    void shouldRejectNullBlockHash() {

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockInfo(
                        NUMBER, null, TIMESTAMP
                )
        );
    }

    @Test
    void shouldRejectNullTimestamp() {

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockInfo(
                        NUMBER, HASH, null
                )
        );
    }

    @Test
    void shouldBeEqualWhenAllFieldsAreSame() {

        BlockInfo block1 = new BlockInfo(
                NUMBER, HASH, TIMESTAMP
        );

        BlockInfo block2 = new BlockInfo(
                NUMBER, HASH, TIMESTAMP
        );

        assertEquals(block1, block2);
        assertEquals(block1.hashCode(), block2.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenBlockNumbersAreDifferent() {

        BlockInfo block1 = new BlockInfo(
                NUMBER, HASH, TIMESTAMP
        );

        BlockInfo block2 = new BlockInfo(
                new BlockNumber(1001L),
                HASH,
                TIMESTAMP
        );

        assertNotEquals(block1, block2);
    }

    @Test
    void shouldNotBeEqualWhenBlockHashesAreDifferent() {

        BlockHash anotherHash =
                new BlockHash("0x" + "c".repeat(64));

        BlockInfo block1 = new BlockInfo(
                NUMBER, HASH, TIMESTAMP
        );

        BlockInfo block2 = new BlockInfo(
                NUMBER, anotherHash, TIMESTAMP
        );

        assertNotEquals(block1, block2);
    }

    @Test
    void shouldNotBeEqualWhenTimestampsAreDifferent() {

        BlockInfo block1 = new BlockInfo(
                NUMBER, HASH, TIMESTAMP
        );

        BlockInfo block2 = new BlockInfo(
                NUMBER, HASH, TIMESTAMP.plusSeconds(12)
        );

        assertNotEquals(block1, block2);
    }
}