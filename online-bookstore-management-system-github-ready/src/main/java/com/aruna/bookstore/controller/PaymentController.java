package com.aruna.bookstore.controller;

import com.aruna.bookstore.service.OrderService;
import com.aruna.bookstore.service.PaymentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    private final OrderService orderService;
    private final PaymentService paymentService;

    public PaymentController(OrderService orderService,
                             PaymentService paymentService) {
        this.orderService = orderService;
        this.paymentService = paymentService;
    }

    @GetMapping("/{orderId}")
    public String payment(@PathVariable Long orderId,
                          Authentication authentication,
                          Model model) {

        var order = orderService.findById(orderId);

        if (!order.getUsername().equals(authentication.getName())) {
            throw new SecurityException("Unauthorized access");
        }

        model.addAttribute("order", order);
        return "payment";
    }

    @PostMapping("/process")
    public String process(@RequestParam Long orderId,
                          @RequestParam String paymentMethod,
                          Authentication authentication) {

        paymentService.process(
                orderId,
                authentication.getName(),
                paymentMethod);

        return "redirect:/orders?paymentSuccess";
    }
}
