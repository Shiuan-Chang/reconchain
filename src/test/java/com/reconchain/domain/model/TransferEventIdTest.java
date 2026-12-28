package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransferEventIdTest {

    private static final long CHAIN_ID = 11155111L;

    private static final TransactionHash TX_HASH =
            new TransactionHash("0x" + "a".repeat(64));

    private static final LogIndex LOG_INDEX =
            new LogIndex(0);

    @Test
    void shouldCreateValidTransferEventId() {

        TransferEventId id = new TransferEventId(
                CHAIN_ID, TX_HASH, LOG_INDEX
        );

        assertEquals(CHAIN_ID, id.chainId());
        assertEquals(TX_HASH, id.transactionHash());
        assertEquals(LOG_INDEX, id.logIndex());
    }

    @Test
    void shouldRejectZeroChainId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEventId(
                        0, TX_HASH, LOG_INDEX
                )
        );
    }

    @Test
    void shouldRejectNegativeChainId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEventId(
                        -1, TX_HASH, LOG_INDEX
                )
        );
    }

    @Test
    void shouldRejectNullTransactionHash() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEventId(
                        CHAIN_ID, null, LOG_INDEX
                )
        );
    }

    @Test
    void shouldRejectNullLogIndex() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEventId(
                        CHAIN_ID, TX_HASH, null
                )
        );
    }

    @Test
    void shouldBeEqualWhenAllFieldsAreSame() {

        TransferEventId id1 = new TransferEventId(
                CHAIN_ID, TX_HASH, LOG_INDEX
        );

        TransferEventId id2 = new TransferEventId(
                CHAIN_ID, TX_HASH, LOG_INDEX
        );

        assertEquals(id1, id2);
        assertEquals(id1.hashCode(), id2.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenChainIdsAreDifferent() {

        TransferEventId id1 = new TransferEventId(
                CHAIN_ID, TX_HASH, LOG_INDEX
        );

        TransferEventId id2 = new TransferEventId(
                1L, TX_HASH, LOG_INDEX
        );

        assertNotEquals(id1, id2);
    }

    @Test
    void shouldNotBeEqualWhenTransactionHashesAreDifferent() {

        TransactionHash anotherHash =
                new TransactionHash("0x" + "b".repeat(64));

        TransferEventId id1 = new TransferEventId(
                CHAIN_ID, TX_HASH, LOG_INDEX
        );

        TransferEventId id2 = new TransferEventId(
                CHAIN_ID, anotherHash, LOG_INDEX
        );

        assertNotEquals(id1, id2);
    }

    @Test
    void shouldNotBeEqualWhenLogIndexesAreDifferent() {

        TransferEventId id1 = new TransferEventId(
                CHAIN_ID, TX_HASH, LOG_INDEX
        );

        TransferEventId id2 = new TransferEventId(
                CHAIN_ID, TX_HASH, new LogIndex(1)
        );

        assertNotEquals(id1, id2);
    }
}