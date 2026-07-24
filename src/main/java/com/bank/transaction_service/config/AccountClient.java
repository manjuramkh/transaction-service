package com.bank.transaction_service.config;

import com.bank.transaction_service.Response.AccountResponse;
import com.bank.transaction_service.util.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountClient {

    private final WebClient webClientBuilder;

    public AccountResponse getAccount(UUID accountId) {

        return webClientBuilder.get()
                .uri("/{id}", accountId)
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        Mono.error(new NotFoundException("Account service returned error: " + response)))
                .bodyToMono(AccountResponse.class)
                .block();
    }
}
