package com.re.session14_bai4.repository;

import com.re.session14_bai4.model.Product;
import jakarta.persistence.LockModeType;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepository {

    @Autowired
    private SessionFactory sessionFactory;

    private Session getSession() {
        return sessionFactory.getCurrentSession();
    }


    public Product findById(Long id) {
        return getSession().find(Product.class, id);
    }

    public Product lockById(Long id) {
        return getSession()
                .createQuery("FROM Product p WHERE p.id = :id", Product.class)
                .setParameter("id", id)
                .setLockMode(LockModeType.PESSIMISTIC_WRITE)
                .uniqueResult();
    }

    public List<Product> findAll() {
        return getSession()
                .createQuery("FROM Product", Product.class)
                .list();
    }

    public void update(Product product) {
        getSession().merge(product);
    }

    public void save(Product product) {
        getSession().persist(product);
    }

    public void delete(Product product) {
        getSession().remove(product);
    }
}