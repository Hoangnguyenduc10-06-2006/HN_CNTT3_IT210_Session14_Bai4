package com.re.session14_bai4.service;

import com.re.session14_bai4.model.Order;
import com.re.session14_bai4.repository.OrderRepository;
import com.re.session14_bai4.service.OrderReleaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderScheduler {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderReleaseService releaseService;

    @Scheduled(fixedRate = 60000)
    public void handleExpiredOrders() {

        List<Order> orders = orderRepository.findExpiredOrders();

        for (Order order : orders) {
            try {
                releaseService.releaseOrder(order);
            } catch (Exception e) {
                System.out.println("Error order: " + order.getId());
            }
        }
    }
}