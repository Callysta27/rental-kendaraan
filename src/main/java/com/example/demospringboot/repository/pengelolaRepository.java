package com.example.demospringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demospringboot.entity.Pengelola;
public interface  pengelolaRepository extends JpaRepository<Pengelola, Long>{
    Pengelola findByUsername(String username);
    
}
