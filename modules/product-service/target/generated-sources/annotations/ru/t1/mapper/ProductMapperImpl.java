package ru.t1.mapper;

import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;
import ru.t1.dto.ProductDto;
import ru.t1.model.Product;
import ru.t1.model.User;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-04T16:04:41+0400",
    comments = "version: 1.6.0, compiler: javac, environment: Java 22.0.2 (Eclipse Adoptium)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductDto productDto) {
        if ( productDto == null ) {
            return null;
        }

        Product product = new Product();

        product.setUser( productDtoToUser( productDto ) );
        product.setId( productDto.getId() );
        product.setAccountNumber( productDto.getAccountNumber() );
        product.setBalance( productDto.getBalance() );
        product.setProductType( productDto.getProductType() );

        return product;
    }

    @Override
    public void updateProductFromDto(ProductDto dto, Product product) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            product.setId( dto.getId() );
        }
        if ( dto.getAccountNumber() != null ) {
            product.setAccountNumber( dto.getAccountNumber() );
        }
        if ( dto.getBalance() != null ) {
            product.setBalance( dto.getBalance() );
        }
        if ( dto.getProductType() != null ) {
            product.setProductType( dto.getProductType() );
        }
    }

    @Override
    public ProductDto toProductDto(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductDto productDto = new ProductDto();

        productDto.setUserId( productUserId( product ) );
        productDto.setId( product.getId() );
        productDto.setAccountNumber( product.getAccountNumber() );
        productDto.setBalance( product.getBalance() );
        productDto.setProductType( product.getProductType() );

        return productDto;
    }

    protected User productDtoToUser(ProductDto productDto) {
        if ( productDto == null ) {
            return null;
        }

        User user = new User();

        user.setId( productDto.getUserId() );

        return user;
    }

    private Long productUserId(Product product) {
        User user = product.getUser();
        if ( user == null ) {
            return null;
        }
        return user.getId();
    }
}
