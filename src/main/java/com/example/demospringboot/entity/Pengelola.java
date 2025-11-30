package com.example.demospringboot.entity;

import jakarta.persistence.Entity;

@Entity
public class Pengelola  extends Aktor{
    private String status_akses;

    public Pengelola(){}

    public Pengelola(Long id,String nama, String username, String password, String role, String status_akses){
        super(id, nama, username, password, role);
        this.status_akses = status_akses;
    }

    public void setStatusAkses(String status_akses){
        this.status_akses = status_akses;
    }

    public String getStatusAkses(){
        return status_akses;
    }
}
