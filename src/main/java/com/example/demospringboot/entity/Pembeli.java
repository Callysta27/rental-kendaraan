package com.example.demospringboot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "pembeli")
public class Pembeli extends Aktor {
    private String status_sewa;

    public Pembeli(){

    }
    public Pembeli(Long id,String nama, String username, String password, String role, String status_sewa){
        super(id, nama, username, password, role);
        this.status_sewa = status_sewa;
    }

    public void setStatusSewa(String status_sewa){
        this.status_sewa = status_sewa;
    }

    public String getStatusSewa(){
        return status_sewa;
    }
}