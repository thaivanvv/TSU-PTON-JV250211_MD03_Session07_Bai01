package com.bai01.service;

import com.bai01.Model.Entity.Category;
import com.bai01.Repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getALl(){
        return categoryRepository.findAll();
    }

    public boolean saveCategory(Category category){
        return categoryRepository.save(category);
    }

    public Category findCategoryById(int id){
        return categoryRepository.findById(id);
    }

    public boolean updateCategory(Category category){
        return categoryRepository.update(category);
    }

    public boolean deleteCategory(int categoryId){
        return categoryRepository.delele(categoryId);
    }
}
