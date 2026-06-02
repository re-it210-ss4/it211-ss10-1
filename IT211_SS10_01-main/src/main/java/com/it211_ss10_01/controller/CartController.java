package com.it211_ss10_01.controller;

import com.it211_ss10_01.model.CartItem;
import com.it211_ss10_01.model.CartItemRequest;
import com.it211_ss10_01.service.CartItemService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@Slf4j
public class CartController {

    @Autowired
    private CartItemService cartItemService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@Valid @RequestBody CartItemRequest request) {
        log.info("Nhận request POST /api/cart/add từ user: {}", request.getUserId());
        CartItem result = cartItemService.addToCart(request);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable String userId) {
        log.info("Nhận request GET /api/cart/{}", userId);
        List<CartItem> result = cartItemService.getCartByUserId(userId);
        return ResponseEntity.ok(result);
    }
}
