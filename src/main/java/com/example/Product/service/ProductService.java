package com.example.Product.service;

import com.example.Product.ProductApplication;
import com.example.Product.dto.CategoryDTO;
import com.example.Product.dto.ProductDTO;
import com.example.Product.entity.Category;
import com.example.Product.entity.Product;
import com.example.Product.exception.CategoryNotFoundException;
import com.example.Product.mapper.ProductMapper;
import com.example.Product.repository.CategoryRepository;
import com.example.Product.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {

    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;

    public ProductDTO createProduct(ProductDTO productDTO){

//        Category category = categoryRepository.findById(productDTO.getCategoryId())
//                .orElseThrow(()-> new RuntimeException("Category not found!"));

        Category category = categoryRepository.findById(productDTO.getCategoryId())
                .orElseThrow(()-> new CategoryNotFoundException("Category id "+productDTO.getCategoryId()+" not Found!"));
        System.out.println(category);



        //DTO TO ENTITY
        Product product = ProductMapper.toProductEntity(productDTO);
        product.setCategory(category);

        product = productRepository.save(product);

        //ENTITY TO DTO

        return ProductMapper.toProductDTO(product);
    }

    //get all products
    public List<ProductDTO> getallproducts(){
        return productRepository.findAll().stream().map(ProductMapper::toProductDTO).toList();
    }

    //get product by id
    public ProductDTO getProductById(Long id){
        Product product = productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));

        return ProductMapper.toProductDTO(product);
    }

    //update product
    public ProductDTO updateProduct(Long id,ProductDTO productDTO){

        Product product = productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not Found"));
        Category category = categoryRepository.findById(productDTO.getCategoryId()).orElseThrow(()->new RuntimeException("Category not found"));

        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setCategory(category);

        productRepository.save(product);
        return ProductMapper.toProductDTO(product);
    }

    //delete product
    public String deleteProduct(Long id){
        productRepository.deleteById(id);
        return "Product has id "+id+" is been deleted";
    }
}
