package ru.t1.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.t1.dto.ProductDto;
import ru.t1.mapper.ProductMapper;
import ru.t1.model.Product;
import ru.t1.repository.ProductRepository;

import java.util.List;

@Transactional(readOnly = true)
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    @Override
    public ProductDto getById(Long id) {
        return productMapper.toProductDto(getEntityById(id));
    }

    private Product getEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product with entered id not found. Id: %d"
                        .formatted(id)));
    }

    @Override
    public List<ProductDto> getAllByUserId(Long userId) {
        return productRepository.findByUserId(userId).stream()
                .map(productMapper::toProductDto).toList();
    }

    @Transactional
    @Override
    public ProductDto save(ProductDto productDto) {
        return productMapper.toProductDto(productRepository.save(productMapper.toEntity(productDto)));
    }

    @Transactional
    @Override
    public ProductDto update(Long id, ProductDto productDto) {
        Product product = getEntityById(id);
        productMapper.updateProductFromDto(productDto, product);
        return productMapper.toProductDto(productRepository.save(product));
    }

}
