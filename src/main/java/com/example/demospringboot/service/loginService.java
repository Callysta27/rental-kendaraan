package com.example.demospringboot.service;

import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Aktor;
@Service
public interface loginService {

    Aktor validateLogin(String username, String password);
}
