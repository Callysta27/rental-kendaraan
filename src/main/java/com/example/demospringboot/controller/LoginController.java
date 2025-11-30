package com.example.demospringboot.controller;

import com.example.demospringboot.entity.Aktor;
import com.example.demospringboot.service.loginService;
import com.example.demospringboot.service.aktorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private aktorService aktorService;

    @Autowired
    private loginService loginService;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/validateLogin")
    public String validateLogin(
            @RequestParam String username,
            @RequestParam String password,
            Model model,
            HttpServletRequest request) {

        Aktor aktor = aktorService.getAktorByUsername(username);

        if (aktor == null) {
            model.addAttribute("error", "Username atau password salah!");
            return "login";
        }

        if (!aktor.getPassword().trim().equals(password.trim())) {
            model.addAttribute("error", "Username atau password salah!");
            return "login";
        }

        String role = aktor.getRole().trim().toLowerCase();

        if (role.equals("pengelola")) {
            request.getSession().setAttribute("Pengelola", aktor);
            return "redirect:/index2";

        } else if (role.equals("pembeli") || role.equals("penyewa")) {
            request.getSession().setAttribute("Penyewa", aktor);
            return "redirect:/index";
        }

        model.addAttribute("error", "Role tidak dikenal!");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
