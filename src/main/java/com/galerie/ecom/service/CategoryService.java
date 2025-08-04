package com.galerie.ecom.service;

import com.galerie.ecom.model.Category;
import com.galerie.ecom.payload.CategoryDTO;
import com.galerie.ecom.payload.CategoryResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {
    CategoryResponse getAllCategories(Integer pageNumber, Integer pageLimit, String sortBy, String sortOrder);
    void createCategory(Category category);

    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryDTO deleteCategory(Long categoryId);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);


}
