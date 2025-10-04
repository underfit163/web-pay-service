package ru.t1.service;

import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import ru.t1.dto.ProductDto;

import java.util.List;

@Validated
public interface ProductService {

    ProductDto getById(@NotNull Long id);

    List<ProductDto> getAllByUserId(@NotNull Long userId);

    ProductDto save(@NotNull ProductDto productDto);

    ProductDto update(@NotNull Long id, @NotNull ProductDto productDto);
}
