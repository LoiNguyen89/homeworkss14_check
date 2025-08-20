package com.ra.controller;

import com.ra.service.CartService;
import com.ra.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;
    private final ProductService productService;

    public CartController(CartService cartService, ProductService productService) {
        this.cartService = cartService;
        this.productService = productService;
    }

    // Xem giỏ hàng
    @GetMapping
    public String showCart(Model model) {
        model.addAttribute("cartItems", cartService.getAllItem());
        model.addAttribute("totalPrice", cartService.getTotalPrice());
        return "user/cart";
    }

    // Thêm sản phẩm vào giỏ
    @GetMapping("/add/{id}")
    public String addProduct(@PathVariable Long id,
                             RedirectAttributes redirect) {
        productService.getProductById(id).ifPresent(cartService::addProduct);
        redirect.addFlashAttribute("success", "Sản phẩm đã được thêm vào giỏ");
        return "redirect:/home";
    }

    // Xóa sản phẩm theo id
    @GetMapping("/remove/{id}")
    public String removeProduct(@PathVariable Long id) {
        cartService.removeProduct(id);
        return "redirect:/cart";
    }

    // Xóa toàn bộ giỏ
    @GetMapping("/clear")
    public String clearCart() {
        cartService.clearCart();
        return "redirect:/cart";
    }
}
