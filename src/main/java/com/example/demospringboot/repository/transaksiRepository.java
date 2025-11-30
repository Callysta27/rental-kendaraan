package com.example.demospringboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demospringboot.entity.Transaksi;

@Repository
public interface transaksiRepository extends JpaRepository<Transaksi, Long> {
    List<Transaksi> findByStatus(String status);
    Transaksi findByKodePeminjaman(String kodePeminjaman);
}
