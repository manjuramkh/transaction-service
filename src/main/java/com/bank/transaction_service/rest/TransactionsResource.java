package com.bank.transaction_service.rest;

import com.bank.transaction_service.model.TransactionDTO;
import com.bank.transaction_service.service.TransactionsService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping(value = "/api/transactions", produces = MediaType.APPLICATION_JSON_VALUE)
public class TransactionsResource {

    private final TransactionsService transactionsService;

    public TransactionsResource(final TransactionsService transactionsService) {
        this.transactionsService = transactionsService;
    }

    @GetMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        List<TransactionDTO> transactionDTO = transactionsService.getAllTransaction();
        return ResponseEntity.status(HttpStatus.OK).body(transactionDTO);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionDTO> getTransactions(
            @PathVariable(name = "transactionId") final UUID transactionId) {
        return ResponseEntity.ok(transactionsService.get(transactionId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<UUID> createTransactions(
            @RequestBody @Valid final TransactionDTO transactionDTO) {
        final UUID createdTransactionId = transactionsService.create(transactionDTO);
        return new ResponseEntity<>(createdTransactionId, HttpStatus.CREATED);
    }

    @PutMapping("/{transactionId}")
    public ResponseEntity<UUID> updateTransactions(
            @PathVariable(name = "transactionId") final UUID transactionId,
            @RequestBody @Valid final TransactionDTO transactionsDTO) {
        transactionsService.update(transactionId, transactionsDTO);
        return ResponseEntity.ok(transactionId);
    }

    @DeleteMapping("/{transactionId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTransactions(
            @PathVariable(name = "transactionId") final UUID transactionId) {
        transactionsService.delete(transactionId);
        return ResponseEntity.noContent().build();
    }

}
