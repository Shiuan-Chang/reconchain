package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LogIndexTest {

    @Test
    void shouldAcceptValidLogIndex() {

        LogIndex logIndex = new LogIndex(5);

        assertEquals(5, logIndex.value());
    }

    @Test
    void shouldAcceptZeroLogIndex() {

        LogIndex logIndex = new LogIndex(0);

        assertEquals(0, logIndex.value());
    }

    @Test
    void shouldRejectNegativeLogIndex() {

        assertThrows(
                InvalidDomainException.class,
                () -> new LogIndex(-1)
        );
    }

    @Test
    void shouldAcceptMaximumLogIndex() {

        LogIndex logIndex =
                new LogIndex(Integer.MAX_VALUE);

        assertEquals(
                Integer.MAX_VALUE,
                logIndex.value()
        );
    }

    @Test
    void shouldBeEqualWhenValuesAreSame() {

        LogIndex index1 = new LogIndex(5);
        LogIndex index2 = new LogIndex(5);

        assertEquals(index1, index2);

        assertEquals(
                index1.hashCode(),
                index2.hashCode()
        );
    }

    @Test
    void shouldNotBeEqualWhenValuesAreDifferent() {

        LogIndex index1 = new LogIndex(5);
        LogIndex index2 = new LogIndex(6);

        assertNotEquals(index1, index2);
    }
}