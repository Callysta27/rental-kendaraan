package com.example.demospringboot.controller;
import com.example.demospringboot.entity.Pengelola;
import com.example.demospringboot.service.pengelolaService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/pengelola")
public class pengelolaController {

    @Autowired
    private pengelolaService pengelolaService;

    // Halaman utama pengelola
    @GetMapping({ "", "/" })
    public String pengelolaPage(Model model, HttpServletRequest request) {

        // if (request.getSession().getAttribute("Pengelola") == null) {
        // request.getSession().setAttribute("pagePengelola", "Pengelola");
        // return "redirect:/login";
        // }

        model.addAttribute("pengelolaList", pengelolaService.getAllPengelola());
        model.addAttribute("pengelolaInfo", new Pengelola());
        model.addAttribute("logPengelola", request.getSession().getAttribute("Pengelola"));

        return "pengelola";
    }

    // Lihat detail pengelola
    @GetMapping("/{id}")
    public String getPengelolaById(
            @PathVariable Long id,
            Model model,
            HttpServletRequest request) {

        model.addAttribute("pengelolaList", pengelolaService.getAllPengelola());
        model.addAttribute("pengelolaInfo", pengelolaService.getPengelolaById(id));
        model.addAttribute("logPengelola", request.getSession().getAttribute("Pengelola"));

        return "aktor";
    }

    // Form tambah pengelola
    @GetMapping("/add")
    public String addPengelola(Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Pengelola") == null) {
            return "redirect:/login";
        }

        model.addAttribute("pengelolaInfo", new Pengelola());
        return "aktor";
    }

    // Form edit
    @GetMapping("/edit/{id}")
    public String editPengelola(@PathVariable Long id, Model model, HttpServletRequest request) {
        if (request.getSession().getAttribute("Pengelola") == null) {
            return "redirect:/login";
        }

        Pengelola pengelola = pengelolaService.getPengelolaById(id);
        model.addAttribute("pengelolaInfo", pengelola);

        return "aktor";
    }

    // Save tambah / edit
    @PostMapping("/save")
    public String savePengelola(@ModelAttribute("pengelolaInfo") Pengelola pengelola) {
        pengelola.setRole("Pengelola");
        pengelolaService.savePengelola(pengelola);
        return "redirect:/pengelola"; // === diperbaiki
    }

    // Hapus pengelola
    @GetMapping("/delete/{id}")
    public String deletePengelola(@PathVariable Long id) {
        pengelolaService.deletePengelola(id);
        return "redirect:/pengelola";
    }
}
