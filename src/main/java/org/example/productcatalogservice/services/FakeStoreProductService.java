package org.example.productcatalogservice.services;

import org.example.productcatalogservice.dtos.FakeStoreProductDto;
import org.example.productcatalogservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FakeStoreProductService implements IProductService {

    // We can only Autowire Bean definition
    @Autowired
    private RestTemplate restTemplate;

    @Override
    public Product getProductById(Long id) {
        String url = "https://fakestoreapi/products/{id}";
        FakeStoreProductDto fakeStoreProductDto = restTemplate.getForObject(url, FakeStoreProductDto.class, id);
        return from(fakeStoreProductDto);
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product createProduct(Product product) {
        return null;
    }

    public Product from (FakeStoreProductDto fakeStoreProductDto){
        return new Product();
    }
}
