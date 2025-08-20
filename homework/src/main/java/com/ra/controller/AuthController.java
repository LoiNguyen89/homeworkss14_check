package com.ra.controller;

import com.ra.dto.UserLoginRequest;
import com.ra.dto.UserRegisterRequest;
import com.ra.dto.UserResponse;
import com.ra.mapper.UserMapper;
import com.ra.model.Role;
import com.ra.model.User;
import com.ra.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    private final UserMapper userMapper;

    public AuthController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new UserRegisterRequest());
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") UserRegisterRequest request,
                           BindingResult result,
                           RedirectAttributes redirect) {
        if (result.hasErrors()) return "auth/register";
        userService.register(userMapper.toModel(request));
        redirect.addFlashAttribute("message", "Đăng ký thành công! Hãy đăng nhập.");
        return "redirect:/auth/login";
    }

    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("login", new UserLoginRequest());
        return "auth/login";
    }

    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("login") UserLoginRequest request,
                        BindingResult result,
                        HttpSession session,
                        Model model) {
        if (result.hasErrors()) return "auth/login";

        return userService.login(request.getUsername(), request.getPassword())
                .map(user -> {
                    UserResponse currentUser = userMapper.toResponse(user);
                    session.setAttribute("currentUser", currentUser);
                    return (currentUser.getRole() == Role.ADMIN) ? "redirect:/admin" : "redirect:/home";
                })
                .orElseGet(() -> {
                    model.addAttribute("error", "Sai tài khoản hoặc mật khẩu");
                    return "auth/login";
                });
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/auth/login";
    }
}
