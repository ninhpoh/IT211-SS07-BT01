package com.medisoft.bt01.transaction;

import com.medisoft.bt01.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TransactionApplication {

    public static void main(String[] args) {
        SpringApplication.run(TransactionApplication.class, args);
    }

    @Bean
    public CommandLineRunner demo(TransactionService transactionService) {
        return args -> {
            transactionService.processPayment("VCB-001", 500_000.0);
        };
    }
}