package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Kendaraan;
import com.example.demospringboot.repository.kendaraanRepository;

@Service
public class kendaraanService {

    @Autowired
    private kendaraanRepository kendaraanRepository;

    // Ambil semua kendaraan
    public List<Kendaraan> getAllKendaraan() {
        return kendaraanRepository.findAll();
    }

    // Ambil kendaraan berdasarkan tipe (tanpa filter status)
    public List<Kendaraan> getKendaraanByTipe(String tipe) {
        if (tipe == null || tipe.isEmpty() || tipe.equalsIgnoreCase("all")) {
            return kendaraanRepository.findAll();
        }
        return kendaraanRepository.findByTipeIgnoreCase(tipe);
    }

    // Ambil semua kendaraan yang tersedia
    public List<Kendaraan> getAllAvailable() {
        return kendaraanRepository.findByStatus("Tersedia");
    }

    // Ambil kendaraan berdasarkan tipe dan status tersedia
    public List<Kendaraan> getAvailableByTipe(String tipe) {
        return kendaraanRepository.findByTipeIgnoreCaseAndStatus(tipe, "Tersedia");
    }

    // Update status kendaraan (Disewa / Tersedia)
    public void updateStatus(Long id, String status) {
        Kendaraan k = kendaraanRepository.findById(id).orElse(null);
        if (k != null) {
            k.setStatus(status);
            kendaraanRepository.save(k);
        }
    }

    // CRUD
    public Kendaraan addKendaraan(Kendaraan obj) {
        obj.setKendaraanId(null); // auto increment
        return kendaraanRepository.save(obj);
    }

    public Kendaraan updateKendaraan(Long id, Kendaraan obj) {
        Kendaraan existing = kendaraanRepository.findById(id).orElse(null);
        if (existing != null) {
            obj.setKendaraanId(id);
            return kendaraanRepository.save(obj);
        }
        return null; // jika ID tidak ditemukan
    }

    public void delete(Long id) {
        kendaraanRepository.deleteById(id);
    }

    public Kendaraan getByJenis(String jenis) {
        List<Kendaraan> kendaraanList = kendaraanRepository.findByTipeIgnoreCase(jenis);
        if (!kendaraanList.isEmpty()) {
            return kendaraanList.get(0); // ambil kendaraan pertama
        }
        return null; // jika tidak ada kendaraan
    }

    public void simpan(Kendaraan k) {
        kendaraanRepository.save(k);
    }

}
