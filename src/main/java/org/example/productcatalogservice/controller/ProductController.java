package org.example.productcatalogservice.controller;

import org.example.productcatalogservice.dtos.ProductDTO;
import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

//    @Autowired
//    private final IProductService productService;

    List<Product> products = new ArrayList<>();
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        Product product1 = new Product();
        product1.setName("Macbook Air");
        product1.setId(1L);
        product1.setDescription("Macbook Air with 16GB RAM and 1 TB SDD");
        product1.setImageUrl("https://www.google.com/image/macbook");
        product1.setPrice(200000.0);
        products.add(product1);
        return products;
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable("id") Long productId){
        return products.stream().filter(p -> p.getId().equals(productId)).findFirst().orElse(null);
    }

    @PostMapping("/products")
    public ProductDTO createProduct(@RequestBody ProductDTO productDto){
        return productDto;
    }

}
