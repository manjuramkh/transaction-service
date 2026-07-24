package com.bank.transaction_service.model;

import com.bank.transaction_service.domain.Direction;
import com.bank.transaction_service.domain.TransactionStatus;
import com.bank.transaction_service.domain.TransactionType;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TransactionDTO {

    private UUID transactionId;

    @Size(max = 255)
    private String paymentId;

    private UUID accountId;

    @Size(max = 255)
    private String idempotencyId;

    private TransactionType transactionType;

    private Direction direction;

    @Digits(integer = 5, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "92.08")
    private BigDecimal amount;

    private TransactionStatus status;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", timezone = "UTC")
    @Schema(type = "string", example = "2026-07-24T10:44:06.714Z")
    private Instant transactionTime;

    @Size(max = 255)
    private String remark;

    @Size(max = 255)
    private String channel;

    private Long version;

}
