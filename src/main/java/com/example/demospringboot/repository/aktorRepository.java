package com.example.demospringboot.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demospringboot.entity.Aktor;

public interface aktorRepository extends JpaRepository<Aktor, Long> {

    Aktor findByUsername(String username);

    @Query("SELECT a FROM Aktor a WHERE a.role = :role")
    List<Aktor> findByRole(@Param("role") String role);

}
