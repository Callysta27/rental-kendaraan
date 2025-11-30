package com.example.demospringboot.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.demospringboot.entity.Pengelola;
import com.example.demospringboot.repository.pengelolaRepository;
@Service
public class pengelolaService {
    @Autowired
    private pengelolaRepository pengelolaRepository;

     public List<Pengelola> getAllPengelola() {
        return pengelolaRepository.findAll();
    }

    public Pengelola getPengelolaById(Long id) {
        return pengelolaRepository.findById(id).orElse(null);
    }

    public Pengelola getPengelolaByUsn(String username) {
        return pengelolaRepository.findByUsername(username);
    }

    // Simpan pengelola (tambah atau update)
    public void savePengelola(Pengelola pengelola) {
        pengelolaRepository.save(pengelola);
    }

    // Hapus pengelola berdasarkan ID
    public void deletePengelola(Long id) {
        pengelolaRepository.deleteById(id);
    }
  
}
