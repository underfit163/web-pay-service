package ru.t1.mapper;

import org.mapstruct.*;
import ru.t1.dto.ProductDto;
import ru.t1.model.Product;

@Mapper(unmappedTargetPolicy = ReportingPolicy.IGNORE,
        componentModel = MappingConstants.ComponentModel.SPRING,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductMapper {
    @Mapping(source = "userId", target = "user.id")
    Product toEntity(ProductDto productDto);

    void updateProductFromDto(ProductDto dto, @MappingTarget Product product);

    @Mapping(source = "user.id", target = "userId")
    ProductDto toProductDto(Product product);

}
