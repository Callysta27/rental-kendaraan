package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Aktor;
import com.example.demospringboot.repository.aktorRepository;

@Service
public class aktorService {
    @Autowired
    private aktorRepository aktorRepository;

    public Aktor getAktorByUsername(String username) {
        return aktorRepository.findByUsername(username);
    }

    public List<Aktor> getAllAktor() {
        return aktorRepository.findAll();
    }

    public Aktor getAktorById(Long id) {
        return aktorRepository.findById(id).orElse(null);
    }

    public void saveAktor(Aktor aktor) {
        aktorRepository.save(aktor);
    }

    public void deleteAktor(Long id) {
        aktorRepository.deleteById(id);
    }

    public long count() {
        return aktorRepository.count();
    }

}
