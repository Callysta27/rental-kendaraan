package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demospringboot.entity.Pembeli;
import com.example.demospringboot.service.aktorService;
import com.example.demospringboot.service.pembeliService;

@Controller
@RequestMapping("/")
public class validateController {

    @SuppressWarnings("unused")
    @Autowired
    private aktorService aktorService;

    @Autowired
    private pembeliService pembeliService;

    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    @PostMapping("/signup/save")
    public String saveSignup(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("confirmPassword") String confirmPassword) {

        if (!password.equals(confirmPassword)) {
            return "redirect:/signup?error=password";
        }

        Pembeli pembeli = new Pembeli();
        pembeli.setNama(name); // OK
        pembeli.setUsername(email); // isi ke username
        pembeli.setPassword(password);
        pembeli.setRole("Penyewa");
        pembeli.setStatusSewa("Belum Sewa");

        pembeliService.save(pembeli); // <-- akan simpan ke Aktor + Pembeli

        return "redirect:/login";
    }
}
