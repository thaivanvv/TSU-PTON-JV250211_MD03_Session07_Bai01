package com.bai01.service;

import com.bai01.Model.Entity.Product;

import java.util.List;

public interface ProductServiceImp {
    List<Product> findAllProducts();
    Product findProductById(long id);
    boolean addProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(long id);
    List<Product> sortList(Long categoryId, String searchName, String sortOrder);
}
