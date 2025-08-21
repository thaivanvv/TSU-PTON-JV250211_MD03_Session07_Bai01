package com.bai01.service;

import com.bai01.Model.Entity.Product;
import com.bai01.Repository.ProductImp;
import com.bai01.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements ProductServiceImp{
    @Autowired
    private ProductImp productRepository;

    @Override
    public List<Product> findAllProducts() {
        return productRepository.getProducts();
    }

    @Override
    public Product findProductById(long id) {
        return productRepository.findProductById(id);
    }

    @Override
    public boolean addProduct(Product product) {
        return productRepository.addProduct(product);
    }

    @Override
    public boolean updateProduct(Product product) {
        return productRepository.updateProduct(product);
    }

    @Override
    public boolean deleteProduct(long id) {
        return productRepository.deleteProduct(id);
    }

    @Override
    public List<Product> sortList(Long categoryId, String searchName, String sortOrder) {
        return productRepository.filterProducts(categoryId,searchName,sortOrder);
    }
}
