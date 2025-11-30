package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Pembeli;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
public interface  pembeliRepository extends JpaRepository<Pembeli, Long>{
    Pembeli findByUsername(String username);

    List<Pembeli> findByRole(String string);

}
