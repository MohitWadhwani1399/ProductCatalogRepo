package org.example.productcatalogservice.dtos;


import lombok.Getter;
import lombok.Setter;
import org.example.productcatalogservice.models.Category;

@Getter
@Setter
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private Double price;
    private CategoryDTO category;
}
