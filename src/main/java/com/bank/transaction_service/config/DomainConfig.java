package com.bank.transaction_service.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@Configuration
@EntityScan("com.bank.transaction_service")
@EnableJpaRepositories("com.bank.transaction_service")
@EnableTransactionManagement
public class DomainConfig {
}
