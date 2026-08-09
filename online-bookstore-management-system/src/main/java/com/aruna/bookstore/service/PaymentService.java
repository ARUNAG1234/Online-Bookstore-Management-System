package com.aruna.bookstore.service;

import com.aruna.bookstore.entity.Order;
import com.aruna.bookstore.entity.Payment;
import com.aruna.bookstore.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderService orderService;

    public PaymentService(PaymentRepository paymentRepository,
                          OrderService orderService) {
        this.paymentRepository = paymentRepository;
        this.orderService = orderService;
    }

    @Transactional
    public Payment process(Long orderId,
                           String username,
                           String paymentMethod) {

        Order order = orderService.findById(orderId);

        if (!order.getUsername().equals(username)) {
            throw new SecurityException("Unauthorized payment");
        }

        if (!"PAYMENT_PENDING".equals(order.getStatus())) {
            throw new IllegalStateException("Order is already processed");
        }

        Payment payment = new Payment(
                order,
                username,
                order.getTotalAmount(),
                paymentMethod,
                "SUCCESS"
        );

        order.setStatus("PAID");

        return paymentRepository.save(payment);
    }
}
