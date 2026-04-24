package com.re.session14_bai4.service;

import com.re.session14_bai4.model.Order;
import com.re.session14_bai4.model.OrderItem;
import com.re.session14_bai4.model.Product;
import com.re.session14_bai4.repository.OrderItemRepository;
import com.re.session14_bai4.repository.OrderRepository;
import com.re.session14_bai4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderReleaseService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public void releaseOrder(Order order) {

        if (!"PENDING".equals(order.getStatus())) {
            return;
        }

        List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());

        for (OrderItem item : items) {

            Product product = productRepository.lockById(item.getProduct().getId());

            if (product != null && "ACTIVE".equals(product.getStatus())) {
                product.setStock(product.getStock() + item.getQuantity());
                product.setReservedStock(product.getReservedStock() - item.getQuantity());
            }
        }

        order.setStatus("EXPIRED");
        orderRepository.update(order);
    }
}