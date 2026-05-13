package com.example.spring_security_project_11.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.security.RolesAllowed;

@RestController
@RequestMapping("/v1/admin")
public class AdminController {

    @RolesAllowed("ADMIN")
    @GetMapping("/vip")
    public String zoneVip() {
        return "Welcome to VIP zone!";
    }

    @RolesAllowed({ "ADMIN", "USER" })
    @GetMapping("/normal")
    public String zoneNormal() {
        return "Welcome to Normal zone!";
    }

    @GetMapping("/info")
    public Authentication getInfoUser() {
        return SecurityContextHolder.getContext().getAuthentication();
    }
}