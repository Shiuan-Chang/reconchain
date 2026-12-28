package com.reconchain.domain.model;

import com.reconchain.domain.exception.InvalidDomainException;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

class TransferEventTest {

    private static final long CHAIN_ID = 11155111L;

    private static final TransferEventId ID =
            new TransferEventId(
                    CHAIN_ID,
                    new TransactionHash("0x" + "a".repeat(64)),
                    new LogIndex(0)
            );

    private static final WalletAddress FROM =
            new WalletAddress("0x" + "a".repeat(40));

    private static final WalletAddress TO =
            new WalletAddress("0x" + "b".repeat(40));

    private static final Token TOKEN = new Token(
            CHAIN_ID,
            new WalletAddress("0x" + "c".repeat(40)),
            "USDC",
            6
    );

    private static final TokenAmount AMOUNT =
            new TokenAmount(new BigInteger("1000000"));

    private static final BlockInfo BLOCK_INFO =
            new BlockInfo(
                    new BlockNumber(1000L),
                    new BlockHash("0x" + "d".repeat(64)),
                    Instant.parse("2026-12-28T10:00:00Z")
            );

    @Test
    void shouldCreateValidTransferEvent() {

        TransferEvent event = new TransferEvent(
                ID, FROM, TO, TOKEN, AMOUNT, BLOCK_INFO
        );

        assertEquals(ID, event.id());
        assertEquals(FROM, event.from());
        assertEquals(TO, event.to());
        assertEquals(TOKEN, event.token());
        assertEquals(AMOUNT, event.amount());
        assertEquals(BLOCK_INFO, event.blockInfo());
    }

    @Test
    void shouldRejectNullId() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEvent(
                        null, FROM, TO, TOKEN, AMOUNT, BLOCK_INFO
                )
        );
    }

    @Test
    void shouldRejectNullFrom() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEvent(
                        ID, null, TO, TOKEN, AMOUNT, BLOCK_INFO
                )
        );
    }

    @Test
    void shouldRejectNullTo() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEvent(
                        ID, FROM, null, TOKEN, AMOUNT, BLOCK_INFO
                )
        );
    }

    @Test
    void shouldRejectNullToken() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEvent(
                        ID, FROM, TO, null, AMOUNT, BLOCK_INFO
                )
        );
    }

    @Test
    void shouldRejectNullAmount() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEvent(
                        ID, FROM, TO, TOKEN, null, BLOCK_INFO
                )
        );
    }

    @Test
    void shouldRejectNullBlockInfo() {

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEvent(
                        ID, FROM, TO, TOKEN, AMOUNT, null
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
                () -> new TransferEvent(
                        ID, FROM, TO,
                        differentChainToken,
                        AMOUNT, BLOCK_INFO
                )
        );
    }

    @Test
    void shouldAcceptZeroAmount() {

        TokenAmount zeroAmount =
                new TokenAmount(BigInteger.ZERO);

        TransferEvent event = new TransferEvent(
                ID, FROM, TO, TOKEN, zeroAmount, BLOCK_INFO
        );

        assertEquals(
                BigInteger.ZERO,
                event.amount().rawAmount()
        );
    }

    @Test
    void shouldAcceptMaximumUint256Amount() {

        BigInteger maxUint256 = BigInteger.ONE
                .shiftLeft(256)
                .subtract(BigInteger.ONE);

        TokenAmount amount = new TokenAmount(maxUint256);

        TransferEvent event = new TransferEvent(
                ID, FROM, TO, TOKEN, amount, BLOCK_INFO
        );

        assertEquals(
                maxUint256,
                event.amount().rawAmount()
        );
    }

    @Test
    void shouldRejectAmountExceedingUint256() {

        BigInteger invalidAmount =
                BigInteger.ONE.shiftLeft(256);

        TokenAmount amount = new TokenAmount(invalidAmount);

        assertThrows(
                InvalidDomainException.class,
                () -> new TransferEvent(
                        ID, FROM, TO, TOKEN, amount, BLOCK_INFO
                )
        );
    }

    @Test
    void shouldAcceptSameSenderAndReceiver() {

        TransferEvent event = new TransferEvent(
                ID, FROM, FROM, TOKEN, AMOUNT, BLOCK_INFO
        );

        assertEquals(event.from(), event.to());
    }

    @Test
    void shouldBeEqualWhenAllFieldsAreSame() {

        TransferEvent event1 = new TransferEvent(
                ID, FROM, TO, TOKEN, AMOUNT, BLOCK_INFO
        );

        TransferEvent event2 = new TransferEvent(
                ID, FROM, TO, TOKEN, AMOUNT, BLOCK_INFO
        );

        assertEquals(event1, event2);
        assertEquals(event1.hashCode(), event2.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenBlockInfoIsDifferent() {

        BlockInfo anotherBlock = new BlockInfo(
                BLOCK_INFO.number(),
                new BlockHash("0x" + "e".repeat(64)),
                BLOCK_INFO.timestamp()
        );

        TransferEvent event1 = new TransferEvent(
                ID, FROM, TO, TOKEN, AMOUNT, BLOCK_INFO
        );

        TransferEvent event2 = new TransferEvent(
                ID, FROM, TO, TOKEN, AMOUNT, anotherBlock
        );

        assertNotEquals(event1, event2);
    }


}