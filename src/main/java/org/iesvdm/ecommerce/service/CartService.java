package org.iesvdm.ecommerce.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.iesvdm.ecommerce.dto.CartItemDto;
import org.iesvdm.ecommerce.dto.CartItemRequestDto;
import org.iesvdm.ecommerce.dto.CartSummaryDto;
import org.iesvdm.ecommerce.model.CartItem;
import org.iesvdm.ecommerce.model.Product;
import org.iesvdm.ecommerce.model.User;
import org.iesvdm.ecommerce.repository.CartItemRepository;
import org.iesvdm.ecommerce.repository.ProductRepository;
import org.iesvdm.ecommerce.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CartService {
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public CartService(
        CartItemRepository cartItemRepository,
        UserRepository userRepository,
        ProductRepository productRepository
    ) {
        this.cartItemRepository = cartItemRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    public CartSummaryDto addItem(CartItemRequestDto request) {
        User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Product product = productRepository.findById(request.getProductId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        Optional<CartItem> existing = cartItemRepository.findByUserIdAndProductId(user.getId(), product.getId());
        CartItem cartItem = existing.orElseGet(() -> new CartItem(request.getQuantity(), user, product));
        if (existing.isPresent()) {
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
        }
        cartItemRepository.save(cartItem);

        return buildSummary(user.getId());
    }

    public CartSummaryDto removeItem(CartItemRequestDto request) {
        User user = userRepository.findById(request.getUserId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Product product = productRepository.findById(request.getProductId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

        CartItem cartItem = cartItemRepository.findByUserIdAndProductId(user.getId(), product.getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cart item not found"));

        int newQuantity = cartItem.getQuantity() - request.getQuantity();
        if (newQuantity < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantity exceeds cart item quantity");
        }
        if (newQuantity == 0) {
            cartItemRepository.delete(cartItem);
        } else {
            cartItem.setQuantity(newQuantity);
            cartItemRepository.save(cartItem);
        }

        return buildSummary(user.getId());
    }

    private CartSummaryDto buildSummary(Long userId) {
        List<CartItem> items = cartItemRepository.findByUserIdOrderByCreatedDateDesc(userId);
        List<CartItemDto> itemDtos = items.stream()
            .map(item -> new CartItemDto(
                item.getId(),
                item.getProduct().getId(),
                item.getProduct().getName(),
                item.getProduct().getPrice(),
                item.getQuantity()
            ))
            .collect(Collectors.toList());

        int totalUnits = items.stream()
            .mapToInt(CartItem::getQuantity)
            .sum();

        BigDecimal totalPrice = items.stream()
            .map(item -> item.getProduct().getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new CartSummaryDto(itemDtos, totalUnits, totalPrice);
    }
}
