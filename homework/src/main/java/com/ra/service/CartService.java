package com.ra.service;

import com.ra.model.CartItem;
import com.ra.model.Product;

import java.util.List;

public interface CartService {
    void addProduct(Product product);

    void removeProduct(Long productId);

    void clearCart();

    double getTotalPrice();

    List<CartItem> getAllItem();
}
