package ru.t1.dto;

import java.math.BigDecimal;

public record PaymentResponseDto(
        boolean success,
        String message,
        Long productId,
        BigDecimal remainingBalance
) {}
