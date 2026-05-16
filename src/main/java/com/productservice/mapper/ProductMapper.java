package com.productservice.mapper;


import com.productservice.dtos.ProductAdminDto;
import com.productservice.dtos.ProductCustomerDto;
import com.productservice.entity.Product;

public class ProductMapper {

    public static ProductAdminDto toAdminDto(Product product) {
        return new ProductAdminDto(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory(),
                product.getBrand(),
                product.getSku(),
                product.getImageUrl(),
                product.getIsActive()
        );
    }

    public static ProductCustomerDto toCustomerDto(Product product) {
        return new ProductCustomerDto(
          product.getId(),
          product.getName(),
          product.getDescription(),
          product.getPrice(),
          product.getCategory(),
          product.getBrand(),
          product.getSku(),
          product.getImageUrl()
        );
    }

    public static Product toEntity(ProductAdminDto productAdminDto) {
        return new Product(
                productAdminDto.getId(),
                productAdminDto.getName(),
                productAdminDto.getDescription(),
                productAdminDto.getPrice(),
                productAdminDto.getQuantity(),
                productAdminDto.getCategory(),
                productAdminDto.getBrand(),
                productAdminDto.getSku(),
                productAdminDto.getImageUrl(),
                productAdminDto.getIsActive()
        );
    }

}
