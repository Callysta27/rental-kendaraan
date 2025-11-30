package com.example.demospringboot.entity;

import jakarta.persistence.Entity;

@Entity
public class Motor extends Kendaraan {

    private String KetersediaanHelm;

    public Motor() {
        super();
        this.setTipe("Motor");
    }

    public Motor(Long id,
            String nama,
            String warna,
            String model,
            Integer tahun,
            String transmisi,
            Integer kapasitasBahanBakar,
            Integer kapasitasBagasi,
            Long harga,
            String KetersediaanHelm) {

        super("Motor",
                nama, warna, model,
                tahun,
                transmisi,
                kapasitasBahanBakar,
                kapasitasBagasi,
                harga);

        this.KetersediaanHelm = KetersediaanHelm;
    }

    public String getKetersediaanHelm() {
        return KetersediaanHelm;
    }

    public void setKetersediaanHelm(String KetersediaanHelm) {
        this.KetersediaanHelm = KetersediaanHelm;
    }
}
