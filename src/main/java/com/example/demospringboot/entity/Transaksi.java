package com.example.demospringboot.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Transaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String kodePeminjaman;
    private LocalDate tanggalTransaksi;

    private String namaPenyewa;
    private String jenisKendaraan;

    private LocalDate tanggalPinjam;
    private LocalDate tanggalKembali;

    private int durasiHari; // gunakan int

    private String status; // default: dipinjam

    @ManyToOne
    @JoinColumn(name = "kendaraan_id", referencedColumnName = "kendaraan_id", nullable = false)
    private Kendaraan kendaraan;

    private double totalBiaya;

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void setTotalBiaya(double totalBiaya) {
        this.totalBiaya = totalBiaya;
    }

    // =================== CONSTRUCTOR ===================
    public Transaksi() {
        this.tanggalTransaksi = LocalDate.now();
        this.kodePeminjaman = generateKodePeminjaman();
        this.status = "dipinjam";
    }

    // =================== METHOD PEMBUAT KODE ===================
    private String generateKodePeminjaman() {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        int random = new Random().nextInt(9000) + 1000;
        return "#GR" + date + "-" + random;
    }

    // =================== GETTER SETTER ===================
    public Long getId() {
        return id;
    }

    public String getKodePeminjaman() {
        return kodePeminjaman;
    }

    public void setKodePeminjaman(String kodePeminjaman) {
        this.kodePeminjaman = kodePeminjaman; // sekarang bisa di-set
    }

    public LocalDate getTanggalTransaksi() {
        return tanggalTransaksi;
    }

    public String getNamaPenyewa() {
        return namaPenyewa;
    }

    public void setNamaPenyewa(String namaPenyewa) {
        this.namaPenyewa = namaPenyewa;
    }

    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public void setJenisKendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
    }

    public LocalDate getTanggalPinjam() {
        return tanggalPinjam;
    }

    public void setTanggalPinjam(LocalDate tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(LocalDate tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public int getDurasiHari() {
        return durasiHari;
    }

    public void setDurasiHari(int durasiHari) { // perbaikan: tipe int
        this.durasiHari = durasiHari;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Kendaraan getKendaraan() {
        return kendaraan;
    }

    public void setKendaraan(Kendaraan kendaraan) {
        this.kendaraan = kendaraan;
    }

    public void setTanggalTransaksi(LocalDate tanggalTransaksi) {
        this.tanggalTransaksi = tanggalTransaksi;
    }
}
