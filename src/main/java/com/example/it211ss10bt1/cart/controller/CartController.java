package com.example.it211ss10bt1.cart.controller;

import com.example.it211ss10bt1.cart.dto.CartItemDto;
import com.example.it211ss10bt1.cart.entity.CartItem;
import com.example.it211ss10bt1.cart.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@Valid @RequestBody CartItemDto cartItemDto) {
        log.info("Received request to add to cart: {}", cartItemDto);
        try {
            CartItem savedItem = cartService.addToCart(cartItemDto);
            return ResponseEntity.ok(savedItem);
        } catch (Exception e) {
            log.error("Error adding to cart: {}", e.getMessage());
            return ResponseEntity.badRequest().body("Could not add item to cart: " + e.getMessage());
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable String userId) {
        log.info("Received request to get cart for userId: {}", userId);
        if (userId == null || userId.trim().isEmpty()) {
            log.warn("Attempted to fetch cart with empty userId");
            return ResponseEntity.badRequest().build();
        }
        List<CartItem> cartItems = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(cartItems);
    }
}
