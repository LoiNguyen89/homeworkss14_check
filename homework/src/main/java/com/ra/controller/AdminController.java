package com.ra.controller;

import com.ra.model.Category;
import com.ra.model.Product;
import com.ra.service.CategoryService;
import com.ra.service.ProductService;
import com.ra.service.StatisticService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    private final CategoryService categoryService;
    private final ProductService productService;
    private final StatisticService statisticService;

    public AdminController(CategoryService categoryService, ProductService productService, StatisticService statisticService) {
        this.categoryService = categoryService;
        this.productService = productService;
        this.statisticService = statisticService;
    }

    @GetMapping
    public String dashboard() {
        return "admin/dashboard";
    }

    // ============ CATEGORY ============
    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategory());
        return "admin/categories/list";
    }

    @GetMapping("/categories/add")
    public String addCategoryForm(Model model) {
        model.addAttribute("category", new Category());
        return "admin/categories/add";
    }

    @PostMapping("/categories/add")
    public String addCategory(@Valid @ModelAttribute("category") Category category,
                              BindingResult result,
                              RedirectAttributes redirect) {
        if (result.hasErrors()) return "admin/categories/add";
        categoryService.createCategory(category);
        redirect.addFlashAttribute("message", "Thêm danh mục thành công");
        return "redirect:/admin/categories";
    }

    @GetMapping("/categories/edit/{id}")
    public String editCategoryForm(@PathVariable Long id, Model model) {
        model.addAttribute("category", categoryService.getCategoryById(id).orElse(null));
        return "admin/categories/edit";
    }

    @PostMapping("/categories/edit")
    public String editCategory(@Valid @ModelAttribute("category") Category category,
                               BindingResult result,
                               RedirectAttributes redirect) {
        if (result.hasErrors()) return "admin/categories/edit";
        categoryService.updateCategory(category.getId(), category);
        redirect.addFlashAttribute("message", "Cập nhật danh mục thành công");
        return "redirect:/admin/categories";
    }

    // ============ PRODUCT ============
    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", productService.getAllProduct());
        return "admin/products/list";
    }

    @GetMapping("/products/add")
    public String addProductForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAllCategory());
        return "admin/products/add";
    }

    @PostMapping("/products/add")
    public String addProduct(@Valid @ModelAttribute("product") Product product,
                             BindingResult result,
                             RedirectAttributes redirect,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategory());
            return "admin/products/add";
        }
        productService.createProduct(product);
        redirect.addFlashAttribute("message", "Thêm sản phẩm thành công");
        return "redirect:/admin/products";
    }

    @GetMapping("/products/edit/{id}")
    public String editProductForm(@PathVariable Long id, Model model) {
        productService.getProductById(id).ifPresent(p -> model.addAttribute("product", p));
        model.addAttribute("categories", categoryService.getAllCategory());
        return "admin/products/edit";
    }

    @PostMapping("/products/edit")
    public String editProduct(@Valid @ModelAttribute("product") Product product,
                              BindingResult result,
                              RedirectAttributes redirect,
                              Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategory());
            return "admin/products/edit";
        }
        productService.updateProduct(product.getId(), product);
        redirect.addFlashAttribute("message", "Cập nhật sản phẩm thành công");
        return "redirect:/admin/products";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirect) {
        if (productService.getProductById(id).isPresent()) {
            productService.deleteProduct(id);
            redirect.addFlashAttribute("message", "Xóa sản phẩm thành công");
        } else {
            redirect.addFlashAttribute("error", "Sản phẩm không tồn tại");
        }
        return "redirect:/admin/products";
    }

    // ============ STATISTIC ============
    @GetMapping("/statistics")
    public String statistic(@RequestParam(required = false) Integer month,
                            @RequestParam(required = false) Integer year,
                            Model model) {
        LocalDate now = LocalDate.now();
        month = (month == null) ? now.getMonthValue() : month;
        year = (year == null) ? now.getYear() : year;

        model.addAttribute("month", month);
        model.addAttribute("year", year);
        model.addAttribute("revenue", statisticService.getRevenue(month, year));
        model.addAttribute("totalProducts", statisticService.getTotalProductsSold(month, year));
        model.addAttribute("bestSelling", statisticService.getBestSellingProducts(month, year));

        return "admin/statistic";
    }
}
