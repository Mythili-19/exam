package com.shopvibe.controller;

import com.shopvibe.model.User;
import com.shopvibe.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") User user,
                                BindingResult result,
                                Model model) {

        if (userService.emailExists(user.getEmail())) {
            result.rejectValue("email", "error.user", "An account with this email already exists");
        }

        if (result.hasErrors()) {
            return "register";
        }

        userService.registerNewUser(user);
        model.addAttribute("registered", true);
        return "login";
    }
}
