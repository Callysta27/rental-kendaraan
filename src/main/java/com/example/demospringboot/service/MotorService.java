package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Motor;
import com.example.demospringboot.repository.MotorRepository;

@Service
public class MotorService {

    @Autowired
    private MotorRepository motorRepository;

    // Ambil semua motor
    public List<Motor> getAllMotor() {
        return motorRepository.findAll();
    }

    // Simpan motor
    public void addMotor(Motor motor) {
        motorRepository.save(motor);
    }

    // Ambil motor berdasarkan ID
    public Motor getMotorById(Long id) {
        return motorRepository.findById(id).orElse(null);
    }

    // Hapus motor
    public void deleteMotor(Long id) {
        motorRepository.deleteById(id);
    }

    
}
