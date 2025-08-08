package com.data.product.service;

import com.data.product.model.entity.Product;
import com.data.product.repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements IProductService {

    @Autowired
    private IProductRepository productRepository;

    // Lấy danh sách sản phẩm
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    // Tìm theo ID
    @Override
    public Product findById(Long id) {
        return productRepository.findById(id);
    }

    // Thêm mới
    @Override
    public void save(Product product) {
        productRepository.save(product);
    }

    // Cập nhật
    @Override
    public void update(Product product) {
        productRepository.update(product);
    }

    // Xóa
    @Override
    public void delete(Long id) {
        productRepository.delete(id);
    }

    // Tìm theo tên
    @Override
    public List<Product> searchByName(String keyword) {
        return productRepository.searchByName(keyword);
    }

    // Lấy danh sách sản phẩm theo phân trang
    @Override
    public List<Product> findByPage(int page, int size) {
        int offset = (page - 1) * size;
        return productRepository.findByPage(offset, size);
    }

    // Đếm sản phẩm (phân trang)
    @Override
    public int count() {
        return productRepository.count();
    }
}
