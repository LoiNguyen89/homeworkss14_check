package com.ra.service.imp;

import com.ra.model.*;
import com.ra.repository.OrderDetailsRepository;
import com.ra.repository.OrderRepository;
import com.ra.service.CartService;
import com.ra.service.OrderService;
import com.ra.service.ProductService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderServiceImp implements OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailsRepository orderDetailRepository;
    private final ProductService productService;
    private final CartService cartService;

    public OrderServiceImp(OrderRepository orderRepository, OrderDetailsRepository orderDetailRepository, ProductService productService, CartService cartService) {
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
        this.productService = productService;
        this.cartService = cartService;
    }

    public Order createOrder(User user, List<CartItem> cartItems) {
        Order order = new Order();
        order.setUser(user);
        order.setTotalMoney(cartService.getTotalPrice());
        order.setCreatedDate(LocalDateTime.now());

        order = orderRepository.save(order);

        for (CartItem item : cartItems) {
            OrderDetails detail = new OrderDetails();
            detail.setOrder(order);
            detail.setProduct(item.getProduct());
            detail.setQuantity(item.getQuantity());
            detail.setPriceBuy(item.getProduct().getPrice());
            orderDetailRepository.save(detail);

            // Tru stock
            Product p = item.getProduct();
            p.setStock(p.getStock() - item.getQuantity());
            productService.updateProduct(p.getId(), p);
        }
        return order;
    }
}
