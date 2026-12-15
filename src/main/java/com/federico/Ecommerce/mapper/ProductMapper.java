package com.federico.Ecommerce.mapper;

import com.federico.Ecommerce.dto.request.Product.RegisterProductDto;
import com.federico.Ecommerce.dto.response.Product.ProductResponseDto;
import com.federico.Ecommerce.models.Entity.Product;
import org.mapstruct.*;


@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "category" ,  source = "categoryId" , ignore = true)
    @Mapping(target = "brand ", source = "brand_Id" , ignore = true)
    Product toEntity(RegisterProductDto dto);

    @Mapping(target = "categoryId", source = "category.categoryId")
    @Mapping(target = "brand_Id" , source = "brand.brand_Id")
    ProductResponseDto toDto(Product entity);

    @BeanMapping(
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    void updateProductFromDto(ProductRequestDto dto, @MappingTarget Product entity);
}