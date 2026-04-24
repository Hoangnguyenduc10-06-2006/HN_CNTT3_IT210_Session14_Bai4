package com.re.session14_bai4.service;

import com.re.session14_bai4.model.Order;
import com.re.session14_bai4.model.OrderItem;
import com.re.session14_bai4.model.Product;
import com.re.session14_bai4.repository.OrderRepository;
import com.re.session14_bai4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Transactional
    public void checkout(Long productId, int qty) {

        Product product = productRepository.lockById(productId);

        if (product.getStock() < qty) {
            throw new RuntimeException("Out of stock");
        }

        product.setStock(product.getStock() - qty);
        product.setReservedStock(product.getReservedStock() + qty);

        productRepository.update(product);

        Order order = new Order();
        order.setStatus("PENDING");
        order.setExpiredAt(LocalDateTime.now().plusMinutes(15));

        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(qty);

        List<OrderItem> items = new ArrayList<>();
        items.add(item);

        order.setItems(items);

        orderRepository.save(order);
    }

    @Transactional
    public void pay(Long orderId) {

        Order order = orderRepository.findById(orderId);

        if (!"PENDING".equals(order.getStatus())) return;

        order.setStatus("PAID");

        orderRepository.update(order);
    }
}