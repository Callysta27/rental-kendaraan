package com.example.demospringboot.repository;

import com.example.demospringboot.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface contactRepository extends JpaRepository<Contact, Long> {
    // Bisa tambah query custom jika perlu
}
