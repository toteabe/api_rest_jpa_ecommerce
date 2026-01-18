package org.iesvdm.ecommerce.dto;

import java.math.BigDecimal;
import java.util.List;

public class CartSummaryDto {
    private List<CartItemDto> items;
    private Integer totalUnits;
    private BigDecimal totalPrice;

    public CartSummaryDto(List<CartItemDto> items, Integer totalUnits, BigDecimal totalPrice) {
        this.items = items;
        this.totalUnits = totalUnits;
        this.totalPrice = totalPrice;
    }

    public List<CartItemDto> getItems() {
        return items;
    }

    public void setItems(List<CartItemDto> items) {
        this.items = items;
    }

    public Integer getTotalUnits() {
        return totalUnits;
    }

    public void setTotalUnits(Integer totalUnits) {
        this.totalUnits = totalUnits;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }
}
