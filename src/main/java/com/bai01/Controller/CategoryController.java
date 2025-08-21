package com.bai01.Controller;

import com.bai01.Model.Entity.Category;
import com.bai01.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String home(Model model){
        List<Category> categories = categoryService.getALl();
        model.addAttribute("categories", categories);
        return "listCategories";
    }

    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("category", new Category());
        return "addCategory";
    }

    @PostMapping("/add")
    public String addCategory(@ModelAttribute Category category){
        categoryService.saveCategory(category);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String update(Model model,@PathVariable("id") int categoryId){
        Category category = categoryService.findCategoryById(categoryId);
        System.out.println(category);
        model.addAttribute("category", category);
        return "editCategory";
    }

    @PostMapping("/edit")
    public String updateCategory(@ModelAttribute Category category){
        categoryService.updateCategory(category);
        return "redirect:/categories";
    }

    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable("id") int id){
        categoryService.deleteCategory(id);
        return "redirect:/categories";
    }
}
