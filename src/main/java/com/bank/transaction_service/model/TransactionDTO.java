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

    @Size(max = 255)
    private TransactionType transactionType;

    @Size(max = 255)
    private Direction direction;

    @Digits(integer = 5, fraction = 2)
    @JsonFormat(shape = JsonFormat.Shape.STRING)
    @Schema(type = "string", example = "92.08")
    private BigDecimal amount;

    @Size(max = 255)
    private TransactionStatus status;

    @Schema(type = "string", example = "18:30")
    private Instant transactionTime;

    @Size(max = 255)
    private String remark;

    @Size(max = 255)
    private String channel;

    private Long version;

}
