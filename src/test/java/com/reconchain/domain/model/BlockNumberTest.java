package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BlockNumberTest {

    @Test
    void shouldAcceptValidBlockNumber() {

        BlockNumber blockNumber = new BlockNumber(1000L);

        assertEquals(1000L, blockNumber.value());
    }

    @Test
    void shouldAcceptZeroBlockNumber() {

        BlockNumber blockNumber = new BlockNumber(0L);

        assertEquals(0L, blockNumber.value());
    }

    @Test
    void shouldRejectNegativeBlockNumber() {

        assertThrows(
                InvalidDomainException.class,
                () -> new BlockNumber(-1L)
        );
    }

    @Test
    void shouldAcceptMaximumBlockNumber() {

        BlockNumber blockNumber =
                new BlockNumber(Long.MAX_VALUE);

        assertEquals(Long.MAX_VALUE, blockNumber.value());
    }

    @Test
    void shouldBeEqualWhenValuesAreSame() {

        BlockNumber block1 = new BlockNumber(1000L);
        BlockNumber block2 = new BlockNumber(1000L);

        assertEquals(block1, block2);

        assertEquals(
                block1.hashCode(),
                block2.hashCode()
        );
    }

    @Test
    void shouldNotBeEqualWhenValuesAreDifferent() {

        BlockNumber block1 = new BlockNumber(1000L);
        BlockNumber block2 = new BlockNumber(1001L);

        assertNotEquals(block1, block2);
    }
}