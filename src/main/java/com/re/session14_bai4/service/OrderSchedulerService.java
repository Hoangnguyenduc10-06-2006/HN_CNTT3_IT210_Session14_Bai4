package com.re.session14_bai4.service;

import com.re.session14_bai4.model.Order;
import com.re.session14_bai4.model.Product;
import com.re.session14_bai4.repository.OrderRepository;
import com.re.session14_bai4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderSchedulerService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Scheduled(fixedRate = 60000)
    public void releaseExpiredOrders() {

        List<Order> orders = orderRepository.findExpiredOrders();

        for (Order order : orders) {
            try {
                release(order);
            } catch (Exception e) {
                System.out.println("error order: " + order.getId());
            }
        }
    }

    @Transactional
    public void release(Order order) {

        if (!"PENDING".equals(order.getStatus())) return;

        order.getItems().forEach(item -> {

            Product product = productRepository.lockById(item.getProduct().getId());

            product.setStock(product.getStock() + item.getQuantity());
            product.setReservedStock(product.getReservedStock() - item.getQuantity());
        });

        order.setStatus("EXPIRED");
        orderRepository.update(order);
    }
}
