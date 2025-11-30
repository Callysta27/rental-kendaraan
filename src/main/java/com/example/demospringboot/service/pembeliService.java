package com.example.demospringboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Pembeli;
import com.example.demospringboot.repository.pembeliRepository;

@Service
public class pembeliService {

    @Autowired
    private pembeliRepository pembeliRepository;

    // Ambil semua penyewa

    // Ambil penyewa berdasarkan ID (untuk edit)
    public Pembeli findById(Long id) {
        Optional<Pembeli> optional = pembeliRepository.findById(id);
        return optional.orElse(null);
    }

    // Ambil penyewa berdasarkan username (opsional, jika dibutuhkan)
    public Pembeli getPembeliByUsername(String username) {
        return pembeliRepository.findByUsername(username);
    }

    // Tambah atau update penyewa
    public void save(Pembeli penyewa) {
        pembeliRepository.save(penyewa);
    }

    // Hapus penyewa berdasarkan ID
    public void deleteById(Long id) {
        pembeliRepository.deleteById(id);
    }

    public List<Pembeli> getAllPenyewa() {
        return pembeliRepository.findByRole("Penyewa");
    }

}
