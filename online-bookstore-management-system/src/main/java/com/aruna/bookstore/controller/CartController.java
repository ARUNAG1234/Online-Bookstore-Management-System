package com.aruna.bookstore.controller;

import com.aruna.bookstore.service.CartService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping
    public String cart(Authentication authentication, Model model) {
        String username = authentication.getName();

        model.addAttribute("cartItems", cartService.getItems(username));
        model.addAttribute("total", cartService.total(username));

        return "cart";
    }

    @PostMapping("/add/{bookId}")
    public String add(@PathVariable Long bookId,
                      Authentication authentication) {
        cartService.add(authentication.getName(), bookId);
        return "redirect:/cart";
    }

    @PostMapping("/update/{itemId}")
    public String update(@PathVariable Long itemId,
                          @RequestParam int quantity,
                          Authentication authentication) {
        cartService.updateQuantity(
                authentication.getName(), itemId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/remove/{itemId}")
    public String remove(@PathVariable Long itemId,
                         Authentication authentication) {
        cartService.remove(authentication.getName(), itemId);
        return "redirect:/cart";
    }
}
