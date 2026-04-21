package com.password.auth.strong_password_auth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PasswordController {

   

    // Handle form submit
    @PostMapping("/auth")
    public String checkPassword(@RequestParam String password) {
        System.out.println("Password entered: " + password);
        return "index";
    }
}
