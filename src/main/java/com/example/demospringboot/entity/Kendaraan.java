package com.example.demospringboot.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name = "kendaraan")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Kendaraan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kendaraan_id;

    @Column(nullable = false)
    private String tipe;

    @Column(name = "nama_kendaraan", nullable = false)
    private String namaKendaraan;

    @Column(name = "warna_kendaraan", nullable = false)
    private String warnaKendaraan;

    @Column(name = "model_kendaraan", nullable = false)
    private String modelKendaraan;

    @Column(name = "tahun_produksi", nullable = false)
    private Integer tahunProduksi;

    @Column(name = "model_transmisi", nullable = false)
    private String modelTransmisi;

    @Column(name = "kapasitas_bahan_bakar", nullable = false)
    private Integer kapasitasBahanBakar;

    @Column(name = "kapasitas_bagasi", nullable = false)
    private Integer kapasitasBagasi;

    @Column(name = "harga_sewa_harian", nullable = false)
    private Long hargaSewaHarian;

    @Column(nullable = false)
    private String status = "Tersedia";

    // 🔹 Constructor Default
    public Kendaraan() {}

    // 🔹 Constructor Full
    public Kendaraan(String tipe, String nama, String warna, String model,
                     Integer tahun, String transmisi, Integer kapasitasBahanBakar,
                     Integer kapasitasBagasi, Long harga) {

        this.tipe = tipe;
        this.namaKendaraan = nama;
        this.warnaKendaraan = warna;
        this.modelKendaraan = model;
        this.tahunProduksi = tahun;
        this.modelTransmisi = transmisi;
        this.kapasitasBahanBakar = kapasitasBahanBakar;
        this.kapasitasBagasi = kapasitasBagasi;
        this.hargaSewaHarian = harga;
    }

    // ======================
    // GETTER SETTER
    // ======================

    public Long getKendaraanId() {
        return kendaraan_id;
    }

    public void setKendaraanId(Long kendaraan_id) {
        this.kendaraan_id = kendaraan_id;
    }

    public String getTipe() {
        return tipe;
    }

    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public void setNamaKendaraan(String namaKendaraan) {
        this.namaKendaraan = namaKendaraan;
    }

    public String getWarnaKendaraan() {
        return warnaKendaraan;
    }

    public void setWarnaKendaraan(String warnaKendaraan) {
        this.warnaKendaraan = warnaKendaraan;
    }

    public String getModelKendaraan() {
        return modelKendaraan;
    }

    public void setModelKendaraan(String modelKendaraan) {
        this.modelKendaraan = modelKendaraan;
    }

    public Integer getTahunProduksi() {
        return tahunProduksi;
    }

    public void setTahunProduksi(Integer tahunProduksi) {
        this.tahunProduksi = tahunProduksi;
    }

    public String getModelTransmisi() {
        return modelTransmisi;
    }

    public void setModelTransmisi(String modelTransmisi) {
        this.modelTransmisi = modelTransmisi;
    }

    public Integer getKapasitasBahanBakar() {
        return kapasitasBahanBakar;
    }

    public void setKapasitasBahanBakar(Integer kapasitasBahanBakar) {
        this.kapasitasBahanBakar = kapasitasBahanBakar;
    }

    public Integer getKapasitasBagasi() {
        return kapasitasBagasi;
    }

    public void setKapasitasBagasi(Integer kapasitasBagasi) {
        this.kapasitasBagasi = kapasitasBagasi;
    }

    public Long getHargaSewaHarian() {
        return hargaSewaHarian;
    }

    public void setHargaSewaHarian(Long hargaSewaHarian) {
        this.hargaSewaHarian = hargaSewaHarian;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
