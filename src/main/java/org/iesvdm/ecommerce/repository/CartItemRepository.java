package org.iesvdm.ecommerce.repository;

import java.util.List;
import java.util.Optional;
import org.iesvdm.ecommerce.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId);

    List<CartItem> findByUserIdOrderByCreatedDateDesc(Long userId);
}
