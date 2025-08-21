package com.bai01.Repository;

import com.bai01.Model.Entity.Product;

import java.util.List;

public interface ProductImp {
    List<Product> getProducts();
    boolean addProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(long id);
    Product findProductById(long id);
    List<Product> filterProducts(Long categoryId, String searchName, String sortOrder);
}
