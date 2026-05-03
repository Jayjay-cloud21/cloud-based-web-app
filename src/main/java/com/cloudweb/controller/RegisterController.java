package com.cloudweb.controller;

import com.cloudweb.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterController {
    private final UserService userService;

    public RegisterController(UserService userService)
    {
        this.userService = userService;
    }

    @RequestMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String email, @RequestParam String username, @RequestParam String password, Model model)
    {
        if(!userService.registerUser(email, username, password))
        {
            model.addAttribute("error", "The email already exists");
            return "register";
        }

        return "redirect:/login";
    }
}
