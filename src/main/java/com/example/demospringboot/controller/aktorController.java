package com.example.demospringboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demospringboot.entity.Aktor;
import com.example.demospringboot.entity.Kendaraan;
import com.example.demospringboot.entity.Pembeli;
import com.example.demospringboot.entity.Pengelola;
import com.example.demospringboot.service.aktorService;
import com.example.demospringboot.service.kendaraanService;
import com.example.demospringboot.service.pembeliService;
import com.example.demospringboot.service.transaksiService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class aktorController {

    @Autowired
    private aktorService aktorService;

    @Autowired
    private pembeliService pembeliService;

    @Autowired
    private kendaraanService kendaraanService;
    @Autowired
    @SuppressWarnings("unused")
    private transaksiService transaksiService;

    // ===============================
    // AUTH
    // ===============================

    // @GetMapping("/login")
    // public String loginPage() {
    // return "login.html";
    // }

    

    // @PostMapping("/validateLogin")
    // public String validateLogin(
    // @RequestParam String username,
    // @RequestParam String password,
    // Model model,
    // HttpServletRequest request) {

    // Aktor aktor = aktorService.getAktorByUsername(username);

    // if (aktor == null) {
    // model.addAttribute("error", "Username atau password salah!");
    // return "login";
    // }

    // if (!aktor.getPassword().trim().equals(password.trim())) {
    // model.addAttribute("error", "Username atau password salah!");
    // return "login";
    // }

    // String role = aktor.getRole().trim().toLowerCase();

    // if (role.equals("pengelola")) {
    // request.getSession().setAttribute("Pengelola", aktor);
    // return "redirect:/index2";

    // } else if (role.equals("pembeli") || role.equals("penyewa")) {
    // request.getSession().setAttribute("Penyewa", aktor);
    // return "redirect:/index";
    // }

    // model.addAttribute("error", "Role tidak dikenal!");
    // return "login";
    // }

    // ===============================
    // HALAMAN AWAL
    // ===============================

    @GetMapping("/open")
    public String openPage(HttpServletRequest request, Model model) {
        model.addAttribute("showLoginBtn",
                request.getSession().getAttribute("pageLogin") != null);
        return "open";
    }

    @GetMapping("/index")
    public String showIndex() {
        return "index";
    }

    @GetMapping("/booking")
    public String bookingPage(Model model) {
        List<Kendaraan> kendaraanList = kendaraanService.getAllKendaraan();
        model.addAttribute("kendaraanList", kendaraanList);
        return "booking";
    }

    // ===============================
    // KENDARAAN
    // ===============================

    @GetMapping({ "/kendaraan", "/kendaraan/" })
    public String kendaraanPage(
            @RequestParam(required = false) String tipe,
            Model model,
            HttpServletRequest request) {

        // Aktor loggedUser = (Aktor) request.getSession().getAttribute("Pengelola");

        // if (loggedUser == null) {
        // return "redirect:/login";
        // }

        List<Kendaraan> kendaraanList;

        if (tipe != null && !tipe.isEmpty() && !tipe.equalsIgnoreCase("all")) {
            kendaraanList = kendaraanService.getKendaraanByTipe(tipe);
        } else {
            kendaraanList = kendaraanService.getAllKendaraan();
        }

        model.addAttribute("kendaraanList", kendaraanList);
        return "kendaraan";
    }

    // ===============================
    // CRUD AKTOR
    // ===============================

    @GetMapping({ "/aktor", "/aktor/" })
    public String aktorPage(Model model, HttpServletRequest request) {
        model.addAttribute("aktorList", aktorService.getAllAktor());
        model.addAttribute("aktorInfo", new Aktor());
        return "Aktor";
    }

    @GetMapping("/aktor/{id}")
    public String getAktorById(@PathVariable Long id, Model model) {
        model.addAttribute("aktorList", aktorService.getAllAktor());
        model.addAttribute("aktorInfo", aktorService.getAktorById(id));
        return "Aktor.html";
    }

    @PostMapping("/aktor/save")
    public String saveAktor(@ModelAttribute("aktorInfo") Aktor aktorForm) {
        Aktor aktorToSave;

        if ("Pengelola".equals(aktorForm.getRole())) {
            aktorToSave = new Pengelola(
                    aktorForm.getId(),
                    aktorForm.getNama(),
                    aktorForm.getUsername(),
                    aktorForm.getPassword(),
                    aktorForm.getRole(),
                    "aktif" // atau nilai default status_akses
            );
        } else if ("Penyewa".equals(aktorForm.getRole())) {
            aktorToSave = new Pembeli(
                    aktorForm.getId(),
                    aktorForm.getNama(),
                    aktorForm.getUsername(),
                    aktorForm.getPassword(),
                    aktorForm.getRole(),
                    "aktif" // atau nilai default status_sewa
            );
        } else {
            aktorToSave = aktorForm;
        }

        aktorService.saveAktor(aktorToSave);
        return "redirect:/aktor";
    }

    @GetMapping("/aktor/delete/{id}")
    public String deleteAktor(@PathVariable("id") Long id) {
        aktorService.deleteAktor(id);
        return "redirect:/aktor";
    }

    // ===============================
    // CRUD PEMBELI
    // ===============================

    @GetMapping("/penyewa")
    public String listPenyewa(Model model) {
        model.addAttribute("penyewaList", pembeliService.getAllPenyewa());
        model.addAttribute("penyewa", new Pembeli()); // buat form tambah baru
        return "penyewa"; // nama file Thymeleaf
    }

    @GetMapping("/penyewa/{id}")
    public String editPenyewa(@PathVariable Long id, Model model) {
        Pembeli penyewa = pembeliService.findById(id);
        model.addAttribute("penyewa", penyewa); // untuk form edit
        model.addAttribute("penyewaList", pembeliService.getAllPenyewa());
        return "penyewa";
    }

    @PostMapping("/penyewa/save")
    public String savePenyewa(@ModelAttribute("penyewa") Pembeli penyewa) {

        if (penyewa.getId() != null) {
            // update existing entity
            Pembeli existing = pembeliService.findById(penyewa.getId());
            existing.setNama(penyewa.getNama());
            existing.setUsername(penyewa.getUsername());
            existing.setStatusSewa(penyewa.getStatusSewa());
            // role tetap "Penyewa"
            existing.setRole("Penyewa");
            pembeliService.save(existing);
        } else {
            // new entity
            penyewa.setRole("Penyewa");
            pembeliService.save(penyewa);
        }

        return "redirect:/penyewa";
    }

    @GetMapping("/penyewa/delete/{id}")
    public String deletePenyewa(@PathVariable Long id) {
        pembeliService.deleteById(id); // hapus penyewa berdasarkan id
        return "redirect:/penyewa"; // setelah hapus, kembali ke daftar penyewa
    }

}
