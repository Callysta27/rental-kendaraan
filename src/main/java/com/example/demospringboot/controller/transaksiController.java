package com.example.demospringboot.controller;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demospringboot.entity.Kendaraan;
import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.service.kendaraanService;
import com.example.demospringboot.service.transaksiService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class transaksiController {

    @Autowired
    private transaksiService transaksiService;
    @Autowired
    private kendaraanService kendaraanService;

    @SuppressWarnings("deprecation")
    @GetMapping("/invoice")
    public String invoicePage(
            @RequestParam String nama,
            @RequestParam String jenisKendaraan,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tanggalPinjam,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tanggalKembali,
            @RequestParam double harga, // harga per hari
            Model model) {

        long durasiHari = java.time.temporal.ChronoUnit.DAYS.between(tanggalPinjam, tanggalKembali);
        if (durasiHari <= 0)
            durasiHari = 1; // minimal 1 hari

        // Gunakan BigDecimal agar aman dari floating point
        java.math.BigDecimal total = java.math.BigDecimal.valueOf(harga)
                .multiply(java.math.BigDecimal.valueOf(durasiHari));

        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
        String totalFormatted = "Rp " + nf.format(total);

        model.addAttribute("totalBiaya", total); // untuk dikirim ke form POST
        model.addAttribute("totalBiayaFormatted", totalFormatted);

        model.addAttribute("kodePeminjaman", generateKodePeminjaman());
        model.addAttribute("tanggalSekarang", LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMMM yyyy")));
        model.addAttribute("nama", nama);
        model.addAttribute("jenisKendaraan", jenisKendaraan);
        model.addAttribute("tanggalPinjam", tanggalPinjam);
        model.addAttribute("tanggalKembali", tanggalKembali);
        model.addAttribute("durasiHari", durasiHari);

        return "invoice";
    }

    @PostMapping("/transaksi/simpan")
    public String simpanTransaksi(
            @RequestParam String kodePeminjaman,
            @RequestParam String nama,
            @RequestParam String jenisKendaraan,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tanggalPinjam,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tanggalKembali,
            @RequestParam int durasiHari,
            @RequestParam double totalBiaya) {

        Kendaraan kendaraan = kendaraanService.getByJenis(jenisKendaraan);

        if (kendaraan == null) {
            return "redirect:/booking?error=kendaraanTidakDitemukan";
        }
        if (!kendaraan.getStatus().equalsIgnoreCase("Tersedia")) {
            return "redirect:/booking?error=kendaraanSedangDisewa";
        }

        Transaksi t = new Transaksi();
        t.setKodePeminjaman(kodePeminjaman);
        t.setNamaPenyewa(nama);
        t.setTanggalPinjam(tanggalPinjam);
        t.setTanggalKembali(tanggalKembali);
        t.setDurasiHari(durasiHari);
        t.setTotalBiaya(totalBiaya);

        t.setStatus("dipinjam"); // WAJIB AGAR TAMPIL DI HISTORY
        t.setKendaraan(kendaraan);

        transaksiService.simpan(t);

        kendaraanService.updateStatus(kendaraan.getKendaraanId(), "dipinjam");

        return "redirect:/booking";
    }

    private String generateKodePeminjaman() {
        LocalDate t = LocalDate.now();
        int random = (int) (Math.random() * 9000 + 1000);
        return "#GR" + t.getYear() + String.format("%02d", t.getMonthValue())
                + String.format("%02d", t.getDayOfMonth()) + "-" + random;
    }

    @GetMapping("/transaksi")
    public String historyPage(Model model, HttpServletRequest request) { // 1. Tambahkan HttpServletRequest

        // 2. Ambil data user dari session
        // Pastikan nama attribute "Pengelola" sesuai dengan yang Anda set saat Login
        // Object loggedUser = request.getSession().getAttribute("Pengelola");

        // // 3. Cek Validasi: Jika user belum login (null), redirect ke login
        // if (loggedUser == null) {
        //     return "redirect:/login"; // Ganti '/open' dengan URL login Anda yang benar
        // }

        // --- Logic asli dijalankan hanya jika user sudah login ---
        List<Transaksi> disewa = transaksiService.getTransaksiByStatus("dipinjam");

        model.addAttribute("transaksiDisewa", disewa);
        model.addAttribute("listTransaksiDipinjam", disewa);
        model.addAttribute("allTransaksi", disewa);

        return "transaksi";
    }

    @PostMapping("/transaksi/pengembalian")
    public String prosesPengembalian(
            @RequestParam String kode,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tanggalPengembalian,
            @RequestParam(required = false, defaultValue = "0") double denda,
            @RequestParam String kondisi) {

        Transaksi t = transaksiService.findByKodePeminjaman(kode);

        if (t == null) {
            return "redirect:/pengembalian?error=notfound";
        }

        t.setStatus("DIKEMBALIKAN");
        t.setTanggalKembali(tanggalPengembalian);

        transaksiService.simpan(t);

        Kendaraan k = t.getKendaraan();
        k.setStatus("Tersedia");
        kendaraanService.simpan(k);

        return "redirect:/transaksi?success";
    }

    @GetMapping("/transaksi/formPengembalian")
    public String formPengembalian(@RequestParam String kode, Model model) {

        Transaksi t = transaksiService.findByKodePeminjaman(kode);

        model.addAttribute("transaksi", t);

        return "transaksi"; // benar, karena form ada di transaksi.html
    }

}
