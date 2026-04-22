package com.example.Product.service;

import com.example.Product.dto.CategoryDTO;
import com.example.Product.entity.Category;
import com.example.Product.exception.CategoryAlreadyExistsException;
import com.example.Product.mapper.CategoryMapper;
import com.example.Product.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
//@AllArgsConstructor
@AllArgsConstructor
public class CategoryService {
        private CategoryRepository categoryRepository;
        //create category
        public CategoryDTO createCategory(CategoryDTO categoryDTO){
            Optional<Category>optionalCategory = categoryRepository.findByName(categoryDTO.getName());
            if(optionalCategory.isPresent()){
                throw new CategoryAlreadyExistsException("Category "+categoryDTO.getName()+" already exists");
            }
            Category category = CategoryMapper.toCategoryEntity(categoryDTO);
            category = categoryRepository.save(category);
            return CategoryMapper.toCategoryDTO(category);
        }

        //get all categories
        public List<CategoryDTO> getAllCategories(){
            return categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDTO).toList();
        }

        //get category by id
        public CategoryDTO getCategoryById(Long id){
            Category category = categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Category not found"));
            return CategoryMapper.toCategoryDTO(category);
        }

        //delete category
        public String deleteCategory(Long id){
            categoryRepository.deleteById(id);
            return "Categroy "+id+" has been deleted";
        }
}
