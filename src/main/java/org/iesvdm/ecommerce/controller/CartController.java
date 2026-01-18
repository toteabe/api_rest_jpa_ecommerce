package org.iesvdm.ecommerce.controller;

import jakarta.validation.Valid;
import org.iesvdm.ecommerce.dto.CartItemRequestDto;
import org.iesvdm.ecommerce.dto.CartSummaryDto;
import org.iesvdm.ecommerce.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/cart-items")
    public ResponseEntity<CartSummaryDto> addItem(@Valid @RequestBody CartItemRequestDto request) {
        return ResponseEntity.ok(cartService.addItem(request));
    }

    @DeleteMapping("/cart-items")
    public ResponseEntity<CartSummaryDto> removeItem(@Valid @RequestBody CartItemRequestDto request) {
        return ResponseEntity.ok(cartService.removeItem(request));
    }
}
