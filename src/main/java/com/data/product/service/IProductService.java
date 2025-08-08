package com.data.product.service;

import com.data.product.model.entity.Product;

import java.util.List;

public interface IProductService {
    List<Product> findAll();
    Product findById(Long id);
    void save(Product product);
    void update(Product product);
    void delete(Long id);

    List<Product> searchByName(String keyword);
    List<Product> findByPage(int page, int size);
    int count();
}
