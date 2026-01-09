package com.example.user_management.controller;

import com.example.user_management.model.User;
import com.example.user_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/userForm")
    public String showForm(Model model) {
        model.addAttribute("user", new User());
        return "userForm"; // Thymeleaf template name
    }

    @PostMapping("/saveUser")
    public String saveUser(User user, Model model) {
        userRepository.save(user);
        model.addAttribute("message", "✅ User saved successfully!");
        return "userForm";
    }
}
