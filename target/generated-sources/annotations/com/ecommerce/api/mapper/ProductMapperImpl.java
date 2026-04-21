package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.ProductRequest;
import com.ecommerce.api.dto.ProductResponse;
import com.ecommerce.api.model.Product;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-04-22T00:17:53+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductRequest request) {
        if ( request == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.description( request.description() );
        product.name( request.name() );
        product.price( request.price() );
        product.stockQuantity( request.stockQuantity() );

        return product.build();
    }

    @Override
    public ProductResponse toResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        UUID id = null;
        String name = null;
        String description = null;
        BigDecimal price = null;
        Integer stockQuantity = null;
        OffsetDateTime createdAt = null;
        OffsetDateTime updatedAt = null;

        id = product.getId();
        name = product.getName();
        description = product.getDescription();
        price = product.getPrice();
        stockQuantity = product.getStockQuantity();
        createdAt = product.getCreatedAt();
        updatedAt = product.getUpdatedAt();

        ProductResponse productResponse = new ProductResponse( id, name, description, price, stockQuantity, createdAt, updatedAt );

        return productResponse;
    }

    @Override
    public void updateEntity(ProductRequest request, Product product) {
        if ( request == null ) {
            return;
        }

        product.setDescription( request.description() );
        product.setName( request.name() );
        product.setPrice( request.price() );
        product.setStockQuantity( request.stockQuantity() );
    }
}
