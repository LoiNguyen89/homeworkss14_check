package com.ra.controller;

import com.ra.dto.UserResponse;
import com.ra.model.CartItem;
import com.ra.model.User;
import com.ra.service.CartService;
import com.ra.service.OrderService;
import com.ra.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {
    private final CartService cartService;
    private final OrderService orderService;
    private final UserService userService;

    public OrderController(CartService cartService, OrderService orderService, UserService userService) {
        this.cartService = cartService;
        this.orderService = orderService;
        this.userService = userService;
    }

    // Trang xác nhận đơn hàng
    @GetMapping("/confirm")
    public String confirm(Model model, HttpSession session) {
        UserResponse currentUser = (UserResponse) session.getAttribute("currentUser");
        model.addAttribute("user", currentUser);
        model.addAttribute("cartItems", cartService.getAllItem());
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        return "user/order";
    }

    // Đặt hàng
    @PostMapping("/place")
    public String place(HttpSession session, RedirectAttributes redirect) {
        UserResponse currentUser = (UserResponse) session.getAttribute("currentUser");
        List<CartItem> items = cartService.getAllItem();

        if (items.isEmpty()) {
            redirect.addFlashAttribute("error", "Giỏ hàng trống!");
            return "redirect:/cart";
        }

        User user = userService.findById(currentUser.getId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        orderService.createOrder(user, items);
        cartService.clearCart();

        redirect.addFlashAttribute("success", "Đặt hàng thành công!");
        return "redirect:/home";
    }
}
