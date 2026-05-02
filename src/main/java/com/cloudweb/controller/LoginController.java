package com.cloudweb.controller;

import com.cloudweb.service.UserService;
import jakarta.servlet.http.HttpSession;
import jdk.jfr.Registered;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {
    private final UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/login")
    public String login() {
        return "login";
    }


    @PostMapping("/login")
    public String authenticateUser(@RequestParam String email, @RequestParam String password, Model model, HttpSession session)
    {
        if (userService.validateUser(email, password)) {
            String username = userService.getUsername(email);
            session.setAttribute("username",username);
            return "redirect:/";
        }

        model.addAttribute("error", "email or password is invalid");
        return "login";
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
