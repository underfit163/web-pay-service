package ru.t1.service;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import ru.t1.dto.PaymentRequestDto;
import ru.t1.dto.PaymentResponseDto;
import ru.t1.dto.ProductDto;

import java.util.List;

@Validated
public interface PaymentService {

    List<ProductDto> getAllByUserId(@NotNull Long userId);

    PaymentResponseDto executePayment(@Valid PaymentRequestDto request);
}
