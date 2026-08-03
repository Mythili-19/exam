package com.shopvibe.controller;

import com.shopvibe.model.Product;
import com.shopvibe.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "products";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    @PostMapping("/add")
    public String addProduct(@Valid @ModelAttribute("product") Product product,
                              BindingResult result,
                              Authentication authentication) {
        if (result.hasErrors()) {
            return "add-product";
        }
        product.setCreatedBy(authentication != null ? authentication.getName() : "unknown");
        productService.saveProduct(product);
        return "redirect:/products";
    }

    @PostMapping("/buy/{id}")
    public String buyProduct(@PathVariable Long id, Model model) {
        boolean success = productService.buyProduct(id);
        model.addAttribute("purchaseSuccess", success);
        model.addAttribute("products", productService.getAllProducts());
        return "redirect:/products?purchase=" + success;
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}
