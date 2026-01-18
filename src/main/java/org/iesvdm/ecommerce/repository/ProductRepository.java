package org.iesvdm.ecommerce.repository;

import org.iesvdm.ecommerce.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Product> findBySkuContainingIgnoreCase(String sku, Pageable pageable);

    Page<Product> findByNameContainingIgnoreCaseAndSkuContainingIgnoreCase(String name, String sku, Pageable pageable);
}
