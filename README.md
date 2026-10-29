# 🚗 GoRent — Sistem Rental Kendaraan

GoRent adalah aplikasi web rental kendaraan berbasis **Spring Boot** yang memungkinkan penyewa memesan mobil, motor, atau bus secara online, sementara pengelola dapat mengatur data kendaraan, pengguna, transaksi, dan pengembalian dari satu dashboard.

## ✨ Fitur

### Penyewa
- Registrasi akun (sign up) dan login
- Melihat daftar kendaraan yang tersedia
- Booking kendaraan dengan memilih tanggal pinjam dan tanggal kembali
- Invoice otomatis berisi kode peminjaman (format `#GRyyyyMMdd-XXXX`), durasi sewa, dan total biaya
- Mengirim pesan melalui halaman Contact

### Pengelola (Admin)
- Dashboard ringkasan: total kendaraan, kendaraan yang sedang disewa, dan total pengguna
- CRUD kendaraan per kategori: **Mobil**, **Motor**, dan **Bus**
- CRUD data aktor (Pengelola & Penyewa)
- Riwayat transaksi yang sedang berjalan
- Proses pengembalian kendaraan (status kendaraan otomatis kembali menjadi *Tersedia*)
- Melihat pesan yang masuk dari pengunjung

## 🛠️ Teknologi

| Komponen | Teknologi |
|---|---|
| Bahasa | Java 17 |
| Framework | Spring Boot 3.5.7 (Web, Data JPA, Validation) |
| Template engine | Thymeleaf |
| Database | MySQL |
| Build tool | Maven (Maven Wrapper tersedia) |
| Lainnya | Lombok, Spring DevTools |

## 🧱 Struktur Data

Aplikasi menerapkan konsep OOP dengan **inheritance** (strategi JPA `JOINED`):

```
Aktor ──┬── Pengelola   (status_akses)
        └── Pembeli     (status_sewa)

Kendaraan (abstract) ──┬── Mobil   (speedMode)
                       ├── Motor   (ketersediaanHelm)
                       └── Bus     (kapasitasPenumpang)

Transaksi ──(ManyToOne)──> Kendaraan
Contact
```

Atribut umum kendaraan: nama, warna, model, tahun produksi, transmisi, kapasitas bahan bakar, kapasitas bagasi, harga sewa harian, dan status (`Tersedia` / `dipinjam`).

## 📁 Struktur Proyek

```
rental-kendaraan/
├── pom.xml
├── mvnw, mvnw.cmd
└── src/main/
    ├── java/com/example/demospringboot/
    │   ├── controller/   # Login, Aktor, Kendaraan, Transaksi, Dashboard, Contact, Signup
    │   ├── entity/       # Aktor, Pengelola, Pembeli, Kendaraan, Mobil, Motor, Bus, Transaksi, Contact
    │   ├── repository/   # Spring Data JPA repositories
    │   └── service/      # Business logic
    └── resources/
        ├── application.properties
        ├── static/       # CSS & JS
        └── templates/    # Halaman Thymeleaf
```

## 🚀 Cara Menjalankan

### Prasyarat
- JDK 17 atau lebih baru
- MySQL 8 (misalnya melalui XAMPP/Laragon)

### Langkah-langkah

1. **Clone repository**
   ```bash
   git clone https://github.com/Callysta27/rental-kendaraan.git
   cd rental-kendaraan
   ```

2. **Buat database**
   ```sql
   CREATE DATABASE rental2;
   ```

3. **Sesuaikan konfigurasi database** di `src/main/resources/application.properties` jika perlu:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/rental2
   spring.datasource.username=root
   spring.datasource.password=
   ```
   Tabel akan dibuat otomatis oleh Hibernate (`ddl-auto=update`).

4. **Jalankan aplikasi**
   ```bash
   # Linux / macOS
   ./mvnw spring-boot:run

   # Windows
   mvnw.cmd spring-boot:run
   ```

5. Buka **http://localhost:8080/open** di browser.

### Membuat akun Pengelola pertama
Halaman sign up hanya membuat akun **Penyewa**. Untuk akun Pengelola, buka `http://localhost:8080/aktor`, isi form, lalu pilih role **Pengelola**.

## 🗺️ Daftar Halaman

| URL | Keterangan |
|---|---|
| `/open` | Halaman pembuka |
| `/login`, `/signup`, `/logout` | Autentikasi |
| `/index` | Beranda penyewa |
| `/booking` | Pemesanan kendaraan |
| `/invoice` | Invoice pemesanan |
| `/contact` | Form kontak |
| `/index2` | Dashboard pengelola |
| `/kendaraan` | Daftar semua kendaraan (filter `?tipe=`) |
| `/Mobil`, `/Motor`, `/Bus` | Kelola data kendaraan per kategori |
| `/aktor`, `/pengelola`, `/penyewa` | Kelola data pengguna |
| `/transaksi` | Riwayat transaksi & pengembalian |
| `/contact/pesan` | Pesan masuk |
- Sebagian pengecekan sesi pada halaman pengelola masih dinonaktifkan, sehingga halaman admin bisa diakses tanpa login.
- Beberapa nama view di controller berbeda huruf besar/kecil dengan nama file template (contoh: `penyewa` vs `Penyewa.html`), yang dapat menyebabkan error di sistem operasi yang *case-sensitive* seperti Linux.

## 👤 Pengembang

**Callysta27** — [github.com/Callysta27](https://github.com/Callysta27)
