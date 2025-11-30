package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Mobil;
import com.example.demospringboot.repository.MobilRepository;

@Service
public class MobilService {

    @Autowired
    private MobilRepository mobilRepository;

    public void saveMobil(Mobil mobil) {
        mobilRepository.save(mobil);
    }

    public List<Mobil> getAllMobil() {
        return mobilRepository.findAll();
    }

    public Mobil getMobilById(Long id) {
        return mobilRepository.findById(id).orElse(null);
    }

    public void deleteMobil(Long id) {
        mobilRepository.deleteById(id);
    }
}
