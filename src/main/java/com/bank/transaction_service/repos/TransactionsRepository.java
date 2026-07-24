package com.bank.transaction_service.repos;

import com.bank.transaction_service.domain.Transaction;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface TransactionsRepository extends JpaRepository<Transaction, UUID> {

    @Query("SELECT t FROM Transaction t WHERE t.accountId = :accountId")
    public Transaction findByAccountId(UUID accountId);
}
