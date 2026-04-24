package com.re.session14_bai4.service;

import com.re.session14_bai4.model.Product;
import com.re.session14_bai4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Product findById(Long id) {
        return productRepository.findById(id);
    }

    @Transactional
    public void update(Product product) {
        productRepository.update(product);
    }

    @Transactional
    public Product lockProduct(Long id) {
        return productRepository.lockById(id);
    }
}

