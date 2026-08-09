package com.aruna.bookstore.controller;

import com.aruna.bookstore.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public String orders(Authentication authentication, Model model) {
        model.addAttribute(
                "orders",
                orderService.findUserOrders(authentication.getName()));
        return "orders";
    }

    @PostMapping("/place")
    public String place(Authentication authentication) {
        var order = orderService.placeOrder(authentication.getName());
        return "redirect:/payment/" + order.getId();
    }
}
