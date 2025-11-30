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
import com.example.demospringboot.entity.Bus;
// import com.example.demospringboot.entity.Kendaraan;
import com.example.demospringboot.entity.Mobil;
import com.example.demospringboot.entity.Motor;
import com.example.demospringboot.service.MobilService;
// import com.example.demospringboot.service.kendaraanService;
import com.example.demospringboot.service.MotorService;
import com.example.demospringboot.service.BusService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class kendaraanController {

    @Autowired
    private MobilService mobilService;
    @Autowired
    private MotorService motorService;
    @Autowired
    private BusService busService;

    // ============================
    // SIMPAN DATA KENDARAAN
    // ============================
    // @PostMapping("/kendaraan/save")
    // public String addKendaraan(
    // @RequestParam("namaKendaraan") String namaKendaraan,
    // @RequestParam("warnaKendaraan") String warnaKendaraan,
    // @RequestParam("modelKendaraan") String modelKendaraan,
    // @RequestParam("tahunProduksi") Integer tahunProduksi,
    // @RequestParam("modelTransmisi") String modelTransmisi,
    // @RequestParam("kapasitasBahanBakar") Integer kapasitasBahanBakar,
    // @RequestParam("kapasitasBagasi") Integer kapasitasBagasi,
    // @RequestParam("hargaSewaHarian") Long hargaSewaHarian,
    // @RequestParam("tipe") String tipe,
    // HttpServletRequest request) {

    // // Cek login
    // Object sessionUser = request.getSession().getAttribute("Pengelola");

    // if (!(sessionUser instanceof Aktor)) {
    // return "redirect:/login";
    // }

    // // Buat objek kendaraan baru
    // Kendaraan kendaraan = new Kendaraan();

    // kendaraan.setNamaKendaraan(namaKendaraan);
    // kendaraan.setWarnaKendaraan(warnaKendaraan);
    // kendaraan.setModelKendaraan(modelKendaraan);
    // kendaraan.setTahunProduksi(tahunProduksi);
    // kendaraan.setModelTransmisi(modelTransmisi);
    // kendaraan.setKapasitasBahanBakar(kapasitasBahanBakar);
    // kendaraan.setKapasitasBagasi(kapasitasBagasi);
    // kendaraan.setHargaSewaHarian(hargaSewaHarian);
    // kendaraan.setTipe(tipe);

    // // Simpan ke database
    // kendaraanService.addKendaraan(kendaraan);

    // return "redirect:/kendaraan?success=1";
    // }

    // ============================
    // HALAMAN MOBIL
    // ============================
    @GetMapping("/Mobil")
    public String mobilPage(Model model) {

        List<Mobil> mobilList = mobilService.getAllMobil();

        model.addAttribute("mobilList", mobilList);
        model.addAttribute("mobilInfo", new Mobil());

        return "Mobil";
    }

    // ============================
    // SIMPAN MOBIL
    // ============================
    @PostMapping("/Mobil/save")
    public String saveMobil(@ModelAttribute("mobilInfo") Mobil mobil) {
        // mobil sudah terisi semua field termasuk speedMode
        mobilService.saveMobil(mobil);
        return "redirect:/Mobil?success=1";
    }

    // ============================
    // EDIT MOBIL
    // ============================
    @GetMapping("/Mobil/edit/{id}")
    public String editMobil(@PathVariable Long id, Model model) {
        Mobil mobil = mobilService.getMobilById(id);
        model.addAttribute("mobilList", mobilService.getAllMobil());
        model.addAttribute("mobilInfo", mobil); // form terisi data mobil
        return "Mobil";
    }

    // ============================
    // DELETE MOBIL
    // ============================
    @GetMapping("/Mobil/delete/{id}")
    public String deleteMobil(@PathVariable Long id) {
        mobilService.deleteMobil(id);
        return "redirect:/Mobil";
    }

    // bus
    @GetMapping("/Bus")
    public String busPage(Model model) {

        List<Bus> busList = busService.getAllBus();

        model.addAttribute("busList", busList);
        model.addAttribute("busInfo", new Bus());

        return "Bus";
    }

    @PostMapping("/Bus/save")
    public String addBus(
            @RequestParam("namaKendaraan") String namaKendaraan,
            @RequestParam("warnaKendaraan") String warnaKendaraan,
            @RequestParam("modelKendaraan") String modelKendaraan,
            @RequestParam("tahunProduksi") Integer tahunProduksi,
            @RequestParam("modelTransmisi") String modelTransmisi,
            @RequestParam("kapasitasBahanBakar") Integer kapasitasBahanBakar,
            @RequestParam("kapasitasBagasi") Integer kapasitasBagasi,
            @RequestParam("hargaSewaHarian") Long hargaSewaHarian,
            @RequestParam("kapasitasPenumpang") Integer kapasitasPenumpang,
            HttpServletRequest request) {

        Bus bus = new Bus();
        bus.setTipe("Bus"); // ✅ ini penting
        bus.setNamaKendaraan(namaKendaraan);
        bus.setWarnaKendaraan(warnaKendaraan);
        bus.setModelKendaraan(modelKendaraan);
        bus.setTahunProduksi(tahunProduksi);
        bus.setModelTransmisi(modelTransmisi);
        bus.setKapasitasBahanBakar(kapasitasBahanBakar);
        bus.setKapasitasBagasi(kapasitasBagasi);
        bus.setHargaSewaHarian(hargaSewaHarian);
        bus.setKapasitasPenumpang(kapasitasPenumpang);

        busService.addBus(bus);

        return "redirect:/Bus?success=1";
    }

    // ============================
    // EDIT BUS
    // ============================
    @GetMapping("/Bus/edit/{id}")
    public String editBus(@PathVariable Long id, Model model) {

        Bus bus = busService.getBusById(id);

        model.addAttribute("busInfo", bus);
        model.addAttribute("busList", busService.getAllBus());

        return "Bus";
    }

    // ============================
    // DELETE BUS
    // ============================
    @GetMapping("/Bus/delete/{id}")
    public String deleteBus(@PathVariable Long id) {
        busService.deleteBus(id);
        return "redirect:/Bus";
    }

    // motor
    @GetMapping("/Motor")
    public String motorPage(Model model) {

        List<Motor> motorList = motorService.getAllMotor();

        model.addAttribute("motorList", motorList);
        model.addAttribute("motorInfo", new Motor());

        return "Motor";
    }

    @PostMapping("/Motor/save")
    public String addMotor(
            @RequestParam("namaKendaraan") String namaKendaraan,
            @RequestParam("warnaKendaraan") String warnaKendaraan,
            @RequestParam("modelKendaraan") String modelKendaraan,
            @RequestParam("tahunProduksi") Integer tahunProduksi,
            @RequestParam("modelTransmisi") String modelTransmisi,
            @RequestParam("kapasitasBahanBakar") Integer kapasitasBahanBakar,
            @RequestParam("kapasitasBagasi") Integer kapasitasBagasi,
            @RequestParam("hargaSewaHarian") Long hargaSewaHarian,
            @RequestParam("KetersediaanHelm") String KetersediaanHelm, // khusus motor
            HttpServletRequest request) {

        // Object sessionUser = request.getSession().getAttribute("Pengelola");
        // if (!(sessionUser instanceof Aktor)) {
        // return "redirect:/login";
        // }

        Motor motor = new Motor();
        motor.setNamaKendaraan(namaKendaraan);
        ;
        motor.setWarnaKendaraan(warnaKendaraan);
        motor.setModelKendaraan(modelKendaraan);
        motor.setTahunProduksi(tahunProduksi);
        motor.setModelTransmisi(modelTransmisi);
        motor.setKapasitasBahanBakar(kapasitasBahanBakar);
        motor.setKapasitasBagasi(kapasitasBagasi);
        motor.setHargaSewaHarian(hargaSewaHarian);
        motor.setKetersediaanHelm(KetersediaanHelm);

        motorService.addMotor(motor);

        return "redirect:/Motor?success=1";
    }

    // ============================
    // EDIT MOTOR
    // ============================
    @GetMapping("/Motor/edit/{id}")
    public String editMotor(@PathVariable Long id, Model model) {

        Motor motor = motorService.getMotorById(id);

        model.addAttribute("motorInfo", motor);
        model.addAttribute("motorList", motorService.getAllMotor());

        return "Motor";
    }

    // ============================
    // DELETE MOTOR
    // ============================
    @GetMapping("/Motor/delete/{id}")
    public String deleteMotor(@PathVariable Long id) {
        motorService.deleteMotor(id);
        return "redirect:/Motor";
    }

}
