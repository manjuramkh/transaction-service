package com.bank.transaction_service.rest;

import com.bank.transaction_service.Response.AccountResponse;
import com.bank.transaction_service.Response.TransactionResponse;
import com.bank.transaction_service.model.TransactionDTO;
import com.bank.transaction_service.service.TransactionService;
import com.bank.transaction_service.util.NotFoundException;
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
@RequestMapping(value = "/api/v1/transactions", produces = MediaType.APPLICATION_JSON_VALUE)
public class TransactionsResource {

    private final TransactionService transactionService;

    public TransactionsResource(final TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {
        List<TransactionDTO> transactionDTO = transactionService.getAllTransaction();
        return ResponseEntity.status(HttpStatus.OK).body(transactionDTO);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionDTO> getTransactions(@PathVariable(name = "transactionId") final UUID transactionId) throws NotFoundException {
        return ResponseEntity.ok(transactionService.get(transactionId));
    }

    @PostMapping
    @ApiResponse(responseCode = "201")
    public ResponseEntity<UUID> createTransactions(@RequestBody @Valid final TransactionDTO transactionDTO) {
        final UUID createdTransactionId = transactionService.create(transactionDTO);
        return new ResponseEntity<>(createdTransactionId, HttpStatus.CREATED);
    }

    @PutMapping("/{transactionId}")
    public ResponseEntity<UUID> updateTransactions(@PathVariable(name = "transactionId") final UUID transactionId, @RequestBody @Valid final TransactionDTO transactionsDTO) throws NotFoundException {
        transactionService.update(transactionId, transactionsDTO);
        return ResponseEntity.ok(transactionId);
    }

    @DeleteMapping("/{transactionId}")
    @ApiResponse(responseCode = "204")
    public ResponseEntity<Void> deleteTransactions(@PathVariable(name = "transactionId") final UUID transactionId) throws NotFoundException {
        transactionService.delete(transactionId);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/account/{accountId}")
    public ResponseEntity<TransactionResponse> getAccountDetails(@PathVariable(name = "accountId") final UUID accountId) throws NotFoundException {
        TransactionResponse transactionResponse = transactionService.getAccountDetails(accountId);
        return ResponseEntity.ok(transactionResponse);
    }

}
