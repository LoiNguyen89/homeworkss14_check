package com.ra.service.imp;

import com.ra.model.CartItem;
import com.ra.model.Product;
import com.ra.service.CartService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CartServiceImp implements CartService {
    private final Map<Long, CartItem> cartItemMap = new HashMap<>();

    @Override
    public void addProduct(Product product) {
        Long productId = product.getId();
        if (cartItemMap.containsKey(productId)) {
            CartItem cartItem = cartItemMap.get(productId);
            cartItem.setQuantity(cartItem.getQuantity() + 1);
        } else {
            cartItemMap.put(productId, new CartItem(productId, product, 1));
        }
    }

    @Override
    public void removeProduct(Long productId) {
        cartItemMap.remove(productId);
    }

    @Override
    public void clearCart() {
        cartItemMap.clear();
    }

    @Override
    public double getTotalPrice() {
        return cartItemMap.values()
                .stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
    }

    @Override
    public List<CartItem> getAllItem() {
        return new ArrayList<>(cartItemMap.values());
    }
}
