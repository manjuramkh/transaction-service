package com.bank.transaction_service.service;

import com.bank.transaction_service.domain.Transaction;
import com.bank.transaction_service.model.TransactionDTO;
import com.bank.transaction_service.repos.TransactionsRepository;
import com.bank.transaction_service.util.NotFoundException;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class TransactionsService {

    private final TransactionsRepository transactionsRepository;

    public TransactionsService(final TransactionsRepository transactionsRepository) {
        this.transactionsRepository = transactionsRepository;
    }

    public List<TransactionDTO> getAllTransaction() {
        final List<Transaction> transactions = transactionsRepository.findAll(Sort.by("transactionId"));
        return transactions.stream()
                .map(transaction -> mapToDTO(transaction, new TransactionDTO()))
                .toList();
    }

    public TransactionDTO get(final UUID transactionId) {
        return transactionsRepository.findById(transactionId)
                .map(transaction -> mapToDTO(transaction, new TransactionDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public UUID create(final TransactionDTO transactionDTO) {
        final Transaction transaction = new Transaction();
        mapToEntity(transactionDTO, transaction);
        return transactionsRepository.save(transaction).getTransactionId();
    }

    public void update(final UUID transactionId, final TransactionDTO transactionDTO) {
        final Transaction transaction = transactionsRepository.findById(transactionId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(transactionDTO, transaction);
        transactionsRepository.save(transaction);
    }

    public void delete(final UUID transactionId) {
        final Transaction transaction = transactionsRepository.findById(transactionId)
                .orElseThrow(NotFoundException::new);
        transactionsRepository.delete(transaction);
    }

    private TransactionDTO mapToDTO(final Transaction transaction,
            final TransactionDTO transactionDTO) {
        transactionDTO.setTransactionId(transaction.getTransactionId());
        transactionDTO.setPaymentId(transaction.getPaymentId());
        transactionDTO.setAccountId(transaction.getAccountId());
        transactionDTO.setIdempotencyId(transaction.getIdempotencyId());
        transactionDTO.setTransactionType(transaction.getTransactionType());
        transactionDTO.setDirection(transaction.getDirection());
        transactionDTO.setAmount(transaction.getAmount());
        transactionDTO.setStatus(transaction.getTransactionStatus());
        transactionDTO.setTransactionTime(transaction.getTransactionTime());
        transactionDTO.setRemark(transaction.getRemark());
        transactionDTO.setChannel(transaction.getChannel());
        transactionDTO.setVersion(transaction.getVersion());
        return transactionDTO;
    }

    private Transaction mapToEntity(final TransactionDTO transactionDTO,
            final Transaction transaction) {
        transaction.setPaymentId(transactionDTO.getPaymentId());
        transaction.setAccountId(transactionDTO.getAccountId());
        transaction.setIdempotencyId(transactionDTO.getIdempotencyId());
        transaction.setTransactionType(transactionDTO.getTransactionType());
        transaction.setDirection(transactionDTO.getDirection());
        transaction.setAmount(transactionDTO.getAmount());
        transaction.setTransactionStatus(transactionDTO.getStatus());
        transaction.setTransactionTime(transactionDTO.getTransactionTime());
        transaction.setRemark(transactionDTO.getRemark());
        transaction.setChannel(transactionDTO.getChannel());
        transaction.setVersion(transactionDTO.getVersion());
        return transaction;
    }

}
