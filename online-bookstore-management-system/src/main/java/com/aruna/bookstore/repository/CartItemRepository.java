package com.aruna.bookstore.repository;

import com.aruna.bookstore.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUsername(String username);
    Optional<CartItem> findByUsernameAndBookId(String username, Long bookId);
    void deleteByUsername(String username);
}
