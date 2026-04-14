package br.com.zenon.fraud;

import java.math.BigDecimal;

public record Transaction(
        int step,
        TransactionType type,
        BigDecimal amount,
        Customer nameOrig,
        Customer nameDest,
        boolean isFraud,
        boolean isFlaggedFraud
        ) {}