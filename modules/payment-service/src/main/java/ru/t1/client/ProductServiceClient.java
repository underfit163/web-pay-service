package ru.t1.client;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import ru.t1.dto.ProductDto;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ProductServiceClient {

    private final RestClient restClient;

    @Value("${services.product-service.url}")
    private String productServiceUrl;

    public ProductDto getProductById(Long id) {
        return restClient.get()
                .uri(productServiceUrl + "/products/{id}", id)
                .retrieve()
                .body(ProductDto.class);
    }

    public List<ProductDto> getAllByUserId(Long userId) {
        return restClient.get()
                .uri(productServiceUrl + "/products/user/{userId}", userId)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public ProductDto updateProductById(Long id, ProductDto productDto) {
        return restClient.put()
                .uri(productServiceUrl + "/products/{id}", id)
                .body(productDto)
                .retrieve()
                .body(ProductDto.class);
    }

}
