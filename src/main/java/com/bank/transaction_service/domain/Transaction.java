package com.bank.transaction_service.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;


@Entity
@Getter
@Setter
@Table(name = "transactions")
public class Transaction {

    @Id
    @Column(nullable = false, updatable = false, columnDefinition = "char(36)")
    @GeneratedValue
    @UuidGenerator
    private UUID transactionId;

    @Column
    private String paymentId;

    @Column(columnDefinition = "char(36)")
    private UUID accountId;

    @Column
    private String idempotencyId;

    @Column
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @Column
    @Enumerated(EnumType.STRING)
    private Direction direction;

    @Column(precision = 10, scale = 2)
    private BigDecimal amount;

    @Column
    @Enumerated(EnumType.STRING)
    private TransactionStatus transactionStatus;

    @Column
    private Instant transactionTime;

    @Column
    private String remark;

    @Column
    private String channel;

    @Column
    @Version
    private Long version;

}
