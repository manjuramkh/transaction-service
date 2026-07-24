package com.bank.transaction_service.service;

import com.bank.transaction_service.Response.AccountResponse;
import com.bank.transaction_service.Response.TransactionResponse;
import com.bank.transaction_service.config.AccountClient;
import com.bank.transaction_service.domain.Transaction;
import com.bank.transaction_service.model.TransactionDTO;
import com.bank.transaction_service.repos.TransactionsRepository;
import com.bank.transaction_service.util.NotFoundException;
import java.util.List;
import java.util.UUID;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


@Service
public class TransactionService {

    private final TransactionsRepository transactionsRepository;

    private final AccountClient accountClient;

    public TransactionService(final TransactionsRepository transactionsRepository, AccountClient accountClient) {
        this.accountClient = accountClient;
        this.transactionsRepository = transactionsRepository;
    }

    public List<TransactionDTO> getAllTransaction() {
        final List<Transaction> transactions = transactionsRepository.findAll(Sort.by("transactionId"));
        return transactions.stream()
                .map(transaction -> mapToDTO(transaction, new TransactionDTO()))
                .toList();
    }

    public TransactionDTO get(final UUID transactionId) throws NotFoundException {
        return transactionsRepository.findById(transactionId)
                .map(transaction -> mapToDTO(transaction, new TransactionDTO()))
                .orElseThrow(NotFoundException::new);
    }

    public UUID create(final TransactionDTO transactionDTO) {
        final Transaction transaction = new Transaction();
        mapToEntity(transactionDTO, transaction);
        return transactionsRepository.save(transaction).getTransactionId();
    }

    public void update(final UUID transactionId, final TransactionDTO transactionDTO) throws NotFoundException {
        final Transaction transaction = transactionsRepository.findById(transactionId)
                .orElseThrow(NotFoundException::new);
        mapToEntity(transactionDTO, transaction);
        transactionsRepository.save(transaction);
    }

    public void delete(final UUID transactionId) throws NotFoundException {
        final Transaction transaction = transactionsRepository.findById(transactionId)
                .orElseThrow(NotFoundException::new);
        transactionsRepository.delete(transaction);
    }


    public TransactionResponse getAccountDetails(final UUID accountId) throws NotFoundException {
        // Verify transactions exist for this account
        final Transaction transaction = transactionsRepository.findByAccountId(accountId);
        if (transaction == null) {
            throw new NotFoundException("No transactions found for account ID: " + accountId);
        }

        AccountResponse accountResponse = accountClient.getAccount(transaction.getAccountId());

        return new TransactionResponse(
                transaction.getTransactionId(),
                transaction.getAccountId(),
                transaction.getAmount(),
                transaction.getTransactionType(),
                transaction.getTransactionStatus(),
                transaction.getChannel(),
                transaction.getRemark(),
                transaction.getTransactionTime(),
                accountResponse

        );
    }

    private TransactionDTO mapToDTO(final Transaction transaction, final TransactionDTO transactionDTO) {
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
