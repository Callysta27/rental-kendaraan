package com.example.demospringboot.entity;

import jakarta.persistence.Entity;

@Entity
public class Mobil extends Kendaraan {

    private boolean speedMode;

    public Mobil() {
        super();
        this.setTipe("Mobil");
    }
    

    public Mobil(Long id,
            String nama,
            String warna,
            String model,
            Integer tahun,
            String transmisi,
            Integer kapasitasBahanBakar,
            Integer kapasitasBagasi,
            Long harga,
            Boolean speedMode) {

        super("Mobil",
                nama, warna, model,
                tahun,
                transmisi,
                kapasitasBahanBakar,
                kapasitasBagasi,
                harga);

        this.speedMode = speedMode;
    }

    public Boolean isSpeedMode() {
        return speedMode;
    }

    public void setSpeedMode(Boolean speedMode) {
        this.speedMode = speedMode;
    }
}
