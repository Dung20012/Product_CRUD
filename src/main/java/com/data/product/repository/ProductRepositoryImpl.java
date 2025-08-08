package com.data.product.repository;

import com.data.product.model.entity.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@Transactional
public class ProductRepositoryImpl implements IProductRepository {

    @Autowired
    private SessionFactory sessionFactory;

    // Lấy all sản phẩm
    @Override
    public List<Product> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("from Product", Product.class)
                .getResultList();
    }

    // Tìm theo ID
    @Override
    public Product findById(Long id) {
        return sessionFactory.getCurrentSession()
                .get(Product.class, id);
    }

    // Thêm mới
    @Override
    public void save(Product product) {
        sessionFactory.getCurrentSession().save(product);
    }

    // Cập nhật
    @Override
    public void update(Product product) {
        sessionFactory.getCurrentSession().update(product);
    }

    // Xóa
    @Override
    public void delete(Long id) {
        Product product = findById(id);
        if (product != null) {
            sessionFactory.getCurrentSession().delete(product);
        }
    }

    // Tìm theo tên
    @Override
    public List<Product> searchByName(String keyword) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "from Product as product where product.productName like :keyword";
        return session.createQuery(hql, Product.class)
                .setParameter("keyword", "%" + keyword + "%")
                .getResultList();
    }

    // Lấy danh sách sản phẩm (phân trang)
    @Override
    public List<Product> findByPage(int offset, int limit) {
        return sessionFactory.getCurrentSession()
                .createQuery("from Product ", Product.class)
                .setFirstResult(offset)
                .setMaxResults(limit)
                .getResultList();
    }

    // Đếm tổng sản phẩm (phân trang)
    @Override
    public int count() {
        String hql = "select count(*) from Product";
        Long count = (Long) sessionFactory.getCurrentSession()
                .createQuery(hql)
                .uniqueResult();
        return count.intValue();
    }
}
