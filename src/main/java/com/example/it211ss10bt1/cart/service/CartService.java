package com.example.it211ss10bt1.cart.service;

import com.example.it211ss10bt1.cart.dto.CartItemDto;
import com.example.it211ss10bt1.cart.entity.CartItem;
import com.example.it211ss10bt1.cart.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartService {

    private final CartItemRepository cartItemRepository;

    @Transactional
    public CartItem addToCart(CartItemDto cartItemDto) {
        log.info("Processing add to cart request: userId={}, productId={}, quantity={}", 
                 cartItemDto.getUserId(), cartItemDto.getProductId(), cartItemDto.getQuantity());

        Optional<CartItem> existingItem = cartItemRepository.findByUserIdAndProductId(
                cartItemDto.getUserId(), cartItemDto.getProductId());

        CartItem cartItem;
        if (existingItem.isPresent()) {
            cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + cartItemDto.getQuantity());
            log.info("Product already in cart. Updated quantity to {} for userId={}, productId={}", 
                     cartItem.getQuantity(), cartItem.getUserId(), cartItem.getProductId());
        } else {
            cartItem = new CartItem();
            cartItem.setUserId(cartItemDto.getUserId());
            cartItem.setProductId(cartItemDto.getProductId());
            cartItem.setQuantity(cartItemDto.getQuantity());
            log.info("Added new product to cart for userId={}, productId={}", 
                     cartItem.getUserId(), cartItem.getProductId());
        }

        CartItem savedItem = cartItemRepository.save(cartItem);
        log.info("Successfully saved cart item with id: {}", savedItem.getId());
        return savedItem;
    }

    public List<CartItem> getCartByUserId(String userId) {
        log.info("Fetching cart items for userId: {}", userId);
        List<CartItem> items = cartItemRepository.findByUserId(userId);
        log.info("Found {} items for userId: {}", items.size(), userId);
        return items;
    }
}
