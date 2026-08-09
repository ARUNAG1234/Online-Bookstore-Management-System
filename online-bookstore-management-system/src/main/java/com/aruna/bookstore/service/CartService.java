package com.aruna.bookstore.service;

import com.aruna.bookstore.entity.Book;
import com.aruna.bookstore.entity.CartItem;
import com.aruna.bookstore.repository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {

    private final CartItemRepository cartRepository;
    private final BookService bookService;

    public CartService(CartItemRepository cartRepository,
                       BookService bookService) {
        this.cartRepository = cartRepository;
        this.bookService = bookService;
    }

    public List<CartItem> getItems(String username) {
        return cartRepository.findByUsername(username);
    }

    @Transactional
    public void add(String username, Long bookId) {
        Book book = bookService.findById(bookId);

        if (book.getStock() <= 0) {
            throw new IllegalStateException("Book is out of stock");
        }

        CartItem item = cartRepository
                .findByUsernameAndBookId(username, bookId)
                .orElse(null);

        if (item == null) {
            item = new CartItem(username, book, 1);
        } else {
            if (item.getQuantity() >= book.getStock()) {
                throw new IllegalStateException("Requested quantity exceeds stock");
            }
            item.setQuantity(item.getQuantity() + 1);
        }

        cartRepository.save(item);
    }

    @Transactional
    public void updateQuantity(String username, Long itemId, int quantity) {
        CartItem item = cartRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found"));

        if (!item.getUsername().equals(username)) {
            throw new SecurityException("Unauthorized cart access");
        }

        if (quantity <= 0) {
            cartRepository.delete(item);
            return;
        }

        if (quantity > item.getBook().getStock()) {
            throw new IllegalStateException("Requested quantity exceeds stock");
        }

        item.setQuantity(quantity);
        cartRepository.save(item);
    }

    @Transactional
    public void remove(String username, Long itemId) {
        CartItem item = cartRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Cart item not found"));

        if (!item.getUsername().equals(username)) {
            throw new SecurityException("Unauthorized cart access");
        }

        cartRepository.delete(item);
    }

    public double total(String username) {
        return getItems(username).stream()
                .mapToDouble(CartItem::getTotalPrice)
                .sum();
    }

    @Transactional
    public void clear(String username) {
        cartRepository.deleteByUsername(username);
    }
}
