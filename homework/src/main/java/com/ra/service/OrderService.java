package com.ra.service;

import com.ra.model.CartItem;
import com.ra.model.Order;
import com.ra.model.User;

import java.util.List;

public interface OrderService {
    Order createOrder(User user, List<CartItem> cartItems);
}
