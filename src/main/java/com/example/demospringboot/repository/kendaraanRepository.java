package com.example.demospringboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospringboot.entity.Kendaraan;

@Repository
public interface kendaraanRepository extends JpaRepository<Kendaraan, Long> {
    // Ambil semua kendaraan yang tersedia
    List<Kendaraan> findByStatus(String status);
    public List<Kendaraan> findByTipeIgnoreCase(String tipe);
    List<Kendaraan> findByTipeIgnoreCaseAndStatus(String tipe, String status);
    // Optional<Kendaraan> findByTipe(String tipe);
    long countByStatus(String status);


    
}
