package org.iesvdm.ecommerce.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.hibernate.validator.constraints.URL;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private UUID uuid;

    @NotBlank
    @Size(max = 120)
    @Column(length = 120, nullable = false)
    private String name;

    @Size(max = 4000)
    @Column(columnDefinition = "TEXT")
    private String descrip;

    @URL
    @Column(length = 2048)
    private String imageUrl;

    @NotBlank
    @Size(max = 120)
    @Column(unique = true, nullable = false)
    private String sku;

    @PositiveOrZero
    @Column(nullable = false)
    private BigDecimal price;

    @PositiveOrZero
    @Column(nullable = false)
    private Integer units;

    @OneToMany(mappedBy = "product")
    @JsonIgnore
    private Set<CartItem> cartItems = new LinkedHashSet<>();

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    @JsonBackReference
    private Category category;

    protected Product() {
        this.uuid = UUID.randomUUID();
    }

    public Product(String name, String descrip, String imageUrl, String sku, BigDecimal price, Integer units, Category category) {
        this.uuid = UUID.randomUUID();
        this.name = name;
        this.descrip = descrip;
        this.imageUrl = imageUrl;
        this.sku = sku;
        this.price = price;
        this.units = units;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescrip() {
        return descrip;
    }

    public void setDescrip(String descrip) {
        this.descrip = descrip;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getUnits() {
        return units;
    }

    public void setUnits(Integer units) {
        this.units = units;
    }

    public Set<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(Set<CartItem> cartItems) {
        this.cartItems = cartItems;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Product product = (Product) o;
        return Objects.equals(uuid, product.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }

    @Override
    public String toString() {
        return "Product{" +
            "id=" + id +
            ", uuid=" + uuid +
            ", name='" + name + '\'' +
            ", descrip='" + shortDescription() + '\'' +
            ", sku='" + sku + '\'' +
            ", price=" + price +
            ", units=" + units +
            ", categoryId=" + (category != null ? category.getId() : null) +
            '}';
    }

    private String shortDescription() {
        if (descrip == null) {
            return null;
        }
        if (descrip.length() <= 100) {
            return descrip;
        }
        return descrip.substring(0, 100) + "...";
    }
}
