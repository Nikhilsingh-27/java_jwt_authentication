package com.example.Product.service;

import com.example.Product.dto.CategoryDTO;
import com.example.Product.entity.Category;
import com.example.Product.mapper.CategoryMapper;
import com.example.Product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CategoryService {
        private CategoryRepository categoryRepository;
        //create category
        public CategoryDTO createCategory(CategoryDTO categoryDTO){
            Category category = CategoryMapper.toCategoryEntity(categoryDTO);
            category = categoryRepository.save(category);
            return CategoryMapper.toCategoryDTO(category);
        }

        //get all categories
        //get category by id
        //delete category
}
