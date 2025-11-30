package com.example.demospringboot.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demospringboot.entity.Kendaraan;
import com.example.demospringboot.entity.Transaksi;
import com.example.demospringboot.repository.kendaraanRepository;
import com.example.demospringboot.repository.transaksiRepository;

@Service
public class transaksiService {

    @Autowired
    private transaksiRepository transaksiRepository;

    @Autowired
    private kendaraanRepository kendaraanRepository;

    public Transaksi simpan(Transaksi t) {
        return transaksiRepository.save(t);
    }

    public List<Transaksi> getTransaksiDipinjam() {
        return transaksiRepository.findByStatus("dipinjam");
    }

    public List<Transaksi> getTransaksiByStatus(String status) {
        return transaksiRepository.findByStatus(status);
    }

    // === PERBAIKAN PALING PENTING ===
    public Transaksi findByKodePeminjaman(String kode) {
        return transaksiRepository.findByKodePeminjaman(kode);
    }

    // proses pengembalian
    public void pengembalian(String kode, LocalDate tanggal, Integer denda, String kondisi) {

        Transaksi transaksi = transaksiRepository.findByKodePeminjaman(kode);

        if (transaksi != null) {

            Kendaraan k = transaksi.getKendaraan();
            if (k != null) {
                k.setStatus("Tersedia");
                kendaraanRepository.save(k);
            }

            transaksiRepository.delete(transaksi);
        }
    }


}
