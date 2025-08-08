package com.data.product.repository;

import com.data.product.model.entity.Product;

import java.util.List;

public interface IProductRepository {
    List<Product> findAll();
    Product findById(Long id);
    void save(Product product);
    void update(Product product);
    void delete(Long id);

    List<Product> searchByName(String keyword);
    List<Product> findByPage(int offset, int limit);
    int count();
}
