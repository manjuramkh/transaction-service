package com.bank.transaction_service.Response;

import com.bank.transaction_service.domain.TransactionStatus;
import com.bank.transaction_service.domain.TransactionType;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionResponse(

        UUID transactionId,
        UUID accountId,
        BigDecimal amount,
        TransactionType transactionType,
        TransactionStatus transactionStatus,
        String channel,
        String remark,
        Instant transactionTime,
        AccountResponse account

) {}