package com.example.demospringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demospringboot.repository.kendaraanRepository;
import com.example.demospringboot.repository.aktorRepository;

@Controller
public class dashboardController {

    @Autowired
    private kendaraanRepository kendaraanRepository;

    @Autowired
    private aktorRepository aktorRepository;

    @GetMapping("/index2")
    public String dashboard(Model model) {
        // Total kendaraan
        long totalKendaraan = kendaraanRepository.count();

        // Kendaraan yang sedang disewa (status "dipinjam")
        long kendaraanDisewa = kendaraanRepository.countByStatus("dipinjam");

        // Total pengguna
        long totalAktor = aktorRepository.count();

        model.addAttribute("totalKendaraan", totalKendaraan);
        model.addAttribute("kendaraanDisewa", kendaraanDisewa);
        model.addAttribute("totalAktor", totalAktor);

        return "index2"; // path ke file HTML
    }
}
