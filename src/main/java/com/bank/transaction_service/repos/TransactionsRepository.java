package com.bank.transaction_service.repos;

import com.bank.transaction_service.domain.Transaction;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TransactionsRepository extends JpaRepository<Transaction, UUID> {
}
