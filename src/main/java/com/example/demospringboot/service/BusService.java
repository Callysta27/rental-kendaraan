package com.example.demospringboot.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Bus;
import com.example.demospringboot.repository.BusRepository;

@Service
public class BusService {

    @Autowired
    private BusRepository busRepository;

    // Ambil semua bus
    public List<Bus> getAllBus() {
        return busRepository.findAll();
    }

    // Simpan bus
    public void addBus(Bus bus) {
        busRepository.save(bus);
    }

    // Ambil bus berdasarkan ID
    public Bus getBusById(Long id) {
        return busRepository.findById(id).orElse(null);
    }

    // Hapus bus
    public void deleteBus(Long id) {
        busRepository.deleteById(id);
    }
}
