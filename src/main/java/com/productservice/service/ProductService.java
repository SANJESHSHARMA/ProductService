package com.productservice.service;

import com.productservice.dtos.ProductAdminDto;
import com.productservice.dtos.ProductCustomerDto;
import com.productservice.entity.Product;
import com.productservice.exception.ProductNotFoundException;
import com.productservice.mapper.ProductMapper;
import com.productservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository  productRepository;

    public ProductCustomerDto getProductForCustomerById(Integer id) throws ProductNotFoundException {
        return ProductMapper.toCustomerDto(
                productRepository.findById(id)
                .orElseThrow(ProductNotFoundException::new));
    }

    public List<ProductCustomerDto> getProductsForCustomer() throws ProductNotFoundException {
        List<ProductCustomerDto> products = new ArrayList<>();
        productRepository.findAll().forEach(
                p->products.add(
                        ProductMapper.toCustomerDto(p)));
        return products;
    }

    public ProductAdminDto addProductAdmin(ProductAdminDto productAdminDto) throws ProductNotFoundException {
        Product product = ProductMapper.toEntity(productAdminDto);
        return ProductMapper.toAdminDto(productRepository.save(product));
    }

    public ProductAdminDto deleteProduct(ProductAdminDto productAdminDto){
        Product product = ProductMapper.toEntity(productAdminDto);
        productRepository.delete(product);
        return productAdminDto;
    }

    public List<ProductAdminDto> getProductsForAdmin() {
        List<ProductAdminDto> products = new ArrayList<>();
        productRepository.findAll().forEach(p->products.add(ProductMapper.toAdminDto(p)));
        return products;
    }

    public ProductAdminDto getProductForAdminById(Integer id) throws ProductNotFoundException {
        return ProductMapper.toAdminDto(productRepository.findById(id).orElseThrow(ProductNotFoundException::new));
    }
}
