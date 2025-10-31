package com.example.demo.controllers;

import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/")
public class SecurityController {

    @GetMapping("/profile")
    public String userProfile(@AuthenticationPrincipal OidcUser principal) {
        String username = principal.getName();
        String email = principal.getAttribute("email");

        System.out.println("User Name: " + username);
        System.out.println("User Email: " + email);
        
        return "User Name: " + username + " User Email: " + email;
    }

    @GetMapping("/admin")
    public String test2() {
        return "Аутентифицирован";
    }
}
