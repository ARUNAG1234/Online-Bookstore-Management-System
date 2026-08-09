package com.aruna.bookstore.service;

import com.aruna.bookstore.entity.*;
import com.aruna.bookstore.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartService cartService;

    public OrderService(OrderRepository orderRepository,
                        CartService cartService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
    }

    @Transactional
    public Order placeOrder(String username) {
        List<CartItem> cartItems = cartService.getItems(username);

        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cart is empty");
        }

        for (CartItem item : cartItems) {
            if (item.getQuantity() > item.getBook().getStock()) {
                throw new IllegalStateException(
                        "Insufficient stock for: " + item.getBook().getTitle());
            }
        }

        double total = cartItems.stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();

        Order order = new Order(username, total, "PAYMENT_PENDING");
        order.setOrderDate(LocalDateTime.now());

        for (CartItem cartItem : cartItems) {
            Book book = cartItem.getBook();

            book.setStock(book.getStock() - cartItem.getQuantity());

            OrderItem orderItem = new OrderItem(
                    book,
                    cartItem.getQuantity(),
                    book.getPrice()
            );

            order.addItem(orderItem);
        }

        Order saved = orderRepository.save(order);
        cartService.clear(username);

        return saved;
    }

    public List<Order> findUserOrders(String username) {
        return orderRepository.findByUsernameOrderByOrderDateDesc(username);
    }

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found"));
    }
}
