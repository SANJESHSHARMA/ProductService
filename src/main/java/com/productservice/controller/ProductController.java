package com.productservice.controller;

import com.productservice.dtos.ProductAdminDto;
import com.productservice.dtos.ProductCustomerDto;
import com.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping()
    public List<ProductCustomerDto> getProducts(){
        return productService.getProductsForCustomer();
    }

    @GetMapping("/{id}")
    public ProductCustomerDto getProduct(@PathVariable("id") Integer id){
        return productService.getProductForCustomerById(id);
    }

    @PostMapping("/admin")
    public ProductAdminDto addProduct(@RequestBody ProductAdminDto productAdminDto){
        return productService.addProductAdmin(productAdminDto);
    }

    @PutMapping("/admin")
    public ProductAdminDto updateProduct(@RequestBody ProductAdminDto productAdminDto){
        return productService.addProductAdmin(productAdminDto);
    }

    @DeleteMapping("/admin")
    public ProductAdminDto deleteProduct(@RequestBody ProductAdminDto productAdminDto){
        return productService.deleteProduct(productAdminDto);
    }

    @GetMapping("/admin")
    public List<ProductAdminDto> getAllProducts(){

        return productService.getProductsForAdmin();
    }

    @GetMapping("/admin/{id}")
    public ProductAdminDto getProductById(@PathVariable("id") Integer id){
        return productService.getProductForAdminById(id);
    }


}
