package com.example.Product.mapper;

import com.example.Product.dto.ProductDTO;
import com.example.Product.entity.Product;

public class ProductMapper {
    //convert entity to dto
    public static ProductDTO toProductDTO(Product product){
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory().getId()
        );
    }

    //convert dto to entity
    public static Product toProductEntity(ProductDTO productDTO){
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(product.getCategory());
        return product;
    }
}
