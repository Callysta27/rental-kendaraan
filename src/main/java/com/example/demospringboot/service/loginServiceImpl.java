package com.example.demospringboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Aktor;
import com.example.demospringboot.repository.aktorRepository;

@Service
public class loginServiceImpl implements loginService {

    @Autowired
    private aktorRepository aktorRepository;

    @Override
    public Aktor validateLogin(String username, String password) {

        Aktor aktor = aktorRepository.findByUsername(username);

        if (aktor == null) {
            return null;
        }

        if (!aktor.getPassword().trim().equals(password.trim())) {
            return null;
        }

        return aktor;
    }
}
