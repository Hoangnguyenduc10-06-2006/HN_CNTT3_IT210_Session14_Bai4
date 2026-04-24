package com.re.session14_bai4.controller;


import com.re.session14_bai4.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public String checkout(@RequestParam Long productId,
                           @RequestParam int quantity) {

        orderService.checkout(productId, quantity);
        return "redirect:/products";
    }

    @GetMapping("/pay/{orderId}")
    public String pay(@PathVariable Long orderId) {
        orderService.pay(orderId);
        return "redirect:/products";
    }
}
