package org.iesvdm.ecommerce.service;

import java.util.List;
import java.util.Optional;
import org.iesvdm.ecommerce.model.Product;
import org.iesvdm.ecommerce.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Page<Product> findAll(String name, String sku, Pageable pageable) {
        boolean hasName = name != null && !name.isBlank();
        boolean hasSku = sku != null && !sku.isBlank();
        if (hasName && hasSku) {
            return productRepository.findByNameContainingIgnoreCaseAndSkuContainingIgnoreCase(name, sku, pageable);
        }
        if (hasName) {
            return productRepository.findByNameContainingIgnoreCase(name, pageable);
        }
        if (hasSku) {
            return productRepository.findBySkuContainingIgnoreCase(sku, pageable);
        }
        return productRepository.findAll(pageable);
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public Product update(Long id, Product product) {
        Product existing = productRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        existing.setName(product.getName());
        existing.setDescrip(product.getDescrip());
        existing.setImageUrl(product.getImageUrl());
        existing.setSku(product.getSku());
        existing.setPrice(product.getPrice());
        existing.setUnits(product.getUnits());
        existing.setCategory(product.getCategory());
        return productRepository.save(existing);
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
