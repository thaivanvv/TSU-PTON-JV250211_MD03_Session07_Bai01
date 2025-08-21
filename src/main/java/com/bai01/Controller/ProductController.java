package com.bai01.Controller;

import com.bai01.Model.Entity.Category;
import com.bai01.Model.Entity.Product;
import com.bai01.service.CategoryService;
import com.bai01.service.ProductService;
import com.bai01.service.ProductServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductServiceImp productService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String getProducts(@RequestParam(required = false) Long categoryId,
                              @RequestParam(required = false) String searchName,
                              @RequestParam(required = false, defaultValue = "asc") String sortOrder,
                              Model model) {
        List<Category> categories = categoryService.getALl();
        List<Product> products = productService.sortList(categoryId,searchName,sortOrder);
        model.addAttribute("products",products);
        return "listProduct";
    }

    @GetMapping("/add")
    public String addProduct(Model model) {
        List<Category> categories = categoryService.getALl();
        model.addAttribute("categories",categories);
        model.addAttribute("product", new Product());
        return "addProduct";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute Product product,RedirectAttributes redirectAttributes) {
        if(productService.addProduct(product)) {
            return "redirect:/products";
        } else {
            redirectAttributes.addAttribute("message","Error validate! Please try fill fields again.");
            return "addProduct";
        }
    }

    @GetMapping("/edit/{id}")
    public String editProduct(@PathVariable("id") long id, Model model) {
        List<Category> categories = categoryService.getALl();
        Product product = productService.findProductById((id));
        model.addAttribute("category",categories);
        System.out.println(product);
        model.addAttribute("product",product);
        return "editProduct";
    }

    @PostMapping("/edit")
    public String editProduct(@ModelAttribute Product product,RedirectAttributes redirectAttributes) {
        if(productService.updateProduct(product)) {
            return "redirect:/products";
        } else {
            redirectAttributes.addAttribute("message","Error validate! Please try fill fields again.");
            return "editProduct";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") long id) {
        if(productService.deleteProduct(id)){
            return "redirect:/products";
        }
        return "addProduct";
    }
}
