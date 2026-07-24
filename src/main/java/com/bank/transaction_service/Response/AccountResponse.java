package com.bank.transaction_service.Response;


import lombok.Data;

import java.util.UUID;

@Data
public class AccountResponse {

    private UUID accountId;
    private UUID customerId;
    private String accountNumber;
    private String accountType;
    private String accountStatus;
    private Double balance;
}
