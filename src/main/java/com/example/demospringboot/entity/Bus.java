package com.example.demospringboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "bus")
public class Bus extends Kendaraan {

    @Column(name = "kapasitas_penumpang", nullable = false)
    private Integer kapasitasPenumpang;

    public Bus() {
        super();
        this.setTipe("Bus");
    }

    public Bus(Long id,
               String nama,
               String warna,
               String model,
               Integer tahun,
               String transmisi,
               Integer kapasitasBahanBakar,
               Integer kapasitasBagasi,
               Long harga,
               Integer kapasitasPenumpang) {

        super("Bus",
              nama,
              warna,
              model,
              tahun,
              transmisi,
              kapasitasBahanBakar,
              kapasitasBagasi,
              harga);

        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    public Integer getKapasitasPenumpang() {
        return kapasitasPenumpang;
    }

    public void setKapasitasPenumpang(Integer kapasitasPenumpang) {
        this.kapasitasPenumpang = kapasitasPenumpang;
    }
}
