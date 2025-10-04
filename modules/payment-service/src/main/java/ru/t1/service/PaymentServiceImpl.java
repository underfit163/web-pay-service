package ru.t1.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.t1.client.ProductServiceClient;
import ru.t1.dto.PaymentRequestDto;
import ru.t1.dto.PaymentResponseDto;
import ru.t1.dto.ProductDto;
import ru.t1.exception.PaymentException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final ProductServiceClient productServiceClient;

    @Override
    public List<ProductDto> getAllByUserId(Long userId) {
        return productServiceClient.getAllByUserId(userId);
    }

    @Override
    public PaymentResponseDto executePayment(PaymentRequestDto request) {
        Long productId = request.productId();
        BigDecimal amount = request.amount();

        ProductDto productDto = productServiceClient.getProductById(productId);

        if (productDto == null) {
            throw new PaymentException("Product with id %d not found".formatted(productId));
        }

        if (productDto.getBalance().compareTo(amount) < 0) {
            throw new PaymentException("Insufficient funds. Balance: %s, Required: %s"
                    .formatted(productDto.getBalance(), amount));
        }

        BigDecimal newBalance = productDto.getBalance().subtract(amount)
                .setScale(2, RoundingMode.HALF_UP);

        productDto.setBalance(newBalance);
        productDto = productServiceClient.updateProductById(productId, productDto);

        return new PaymentResponseDto(
                true,
                "Payment successful",
                productDto.getId(),
                productDto.getBalance());
    }
}
