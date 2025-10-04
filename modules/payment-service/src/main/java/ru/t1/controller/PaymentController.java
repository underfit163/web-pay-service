package ru.t1.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.t1.dto.PaymentRequestDto;
import ru.t1.dto.PaymentResponseDto;
import ru.t1.dto.ProductDto;
import ru.t1.service.PaymentService;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @GetMapping("/products/{userId}")
    public List<ProductDto> getProductsByUserId(@PathVariable Long userId) {
        return paymentService.getAllByUserId(userId);
    }

    @PostMapping
    public PaymentResponseDto pay(@RequestBody PaymentRequestDto paymentRequestDto) {
        return paymentService.executePayment(paymentRequestDto);
    }
}