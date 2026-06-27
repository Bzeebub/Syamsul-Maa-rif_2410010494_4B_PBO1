[README.md](https://github.com/user-attachments/files/29409707/README.md)
# Sistem Manajemen Perpustakaan
### Ujian Akhir Semester - Pemrograman Berbasis Objek 1
**Universitas Islam Kalimantan Muhammad Arsyad Al Banjari Banjarmasin**  
Fakultas Teknologi Informasi - Program Studi Teknik Informatika

---

## Deskripsi Program

**Sistem Manajemen Perpustakaan** adalah aplikasi berbasis konsol (CLI) yang dibangun menggunakan bahasa pemrograman Java dengan pendekatan Object-Oriented Programming (OOP). Program ini mengelola data buku, anggota perpustakaan, serta proses peminjaman dan pengembalian buku.

### Fitur Utama:
- Manajemen data **Buku** (tambah, tampil, cari)
- Manajemen **Anggota** biasa dan premium (dengan inheritance)
- Proses **Peminjaman** dan **Pengembalian** buku
- **Laporan** statistik perpustakaan
- Validasi input dan **Error Handling** lengkap

---

## Struktur Class

```
SistemPerpustakaan (Main)
│
├── Buku.java            → menyimpan data buku
├── Anggota.java         → class induk anggota
├── AnggotaPremium.java  → extends Anggota (Inheritance)
└── Peminjaman.java      → menyimpan data transaksi
```

---

## Cara Menjalankan

1. Buka **NetBeans IDE**
2. Pilih **File → New Project → Java Application**
3. Masukkan semua file `.java` ke dalam package `perpustakaan`
4. Klik kanan project → **Run**

---

## Tabel Penilaian

| No | Materi | Nilai Maks | Nilai Saya | Lokasi dalam Kode |
|----|--------|-----------|------------|-------------------|
| 1 | **Class** | 5 | 5 | `Buku.java`, `Anggota.java`, `AnggotaPremium.java`, `Peminjaman.java`, `SistemPerpustakaan.java` |
| 2 | **Object** | 5 | 5 | `SistemPerpustakaan.java` → `new Buku(...)`, `new Anggota(...)`, `new AnggotaPremium(...)`, `new Peminjaman(...)` |
| 3 | **Atribut** | 5 | 5 | Semua class memiliki atribut private (kodeBuku, judul, nama, dll) |
| 4 | **Constructor** | 5 | 5 | Semua class memiliki constructor berparameter |
| 5 | **Mutator** | 5 | 5 | Setter methods: `setJudul()`, `setNama()`, `setTersedia()`, dll |
| 6 | **Accessor** | 5 | 5 | Getter methods: `getJudul()`, `getNama()`, `isTersedia()`, dll |
| 7 | **Encapsulation** | 5 | 5 | Semua atribut `private`, diakses via getter/setter |
| 8 | **Inheritance** | 5 | 5 | `AnggotaPremium extends Anggota` + `super()` constructor |
| 9 | **Polymorphism** | 10 | 10 | Method `tampilInfo()` di-override di `AnggotaPremium`, dipanggil via referensi parent `Anggota` |
| 10 | **Seleksi** | 5 | 5 | `switch` menu, `if` cek duplikat, cek ketersediaan buku |
| 11 | **Perulangan** | 5 | 5 | `while` loop menu, `for` loop array buku/anggota/peminjaman |
| 12 | **IO Sederhana** | 10 | 10 | `Scanner` untuk input, `System.out.println` untuk output |
| 13 | **Array** | 15 | 15 | `Buku[]`, `Anggota[]`, `Peminjaman[]` dengan ukuran 100 |
| 14 | **Error Handling** | 15 | 15 | `try-catch` untuk `NumberFormatException`, `IllegalArgumentException`, `IllegalStateException`, `ArrayIndexOutOfBoundsException` |
| | **TOTAL** | **100** | **100** | |

---

## Penjelasan Konsep OOP

### 1. Encapsulation
Semua atribut di setiap class dibuat `private` sehingga tidak bisa diakses langsung dari luar. Akses dilakukan melalui method getter dan setter.

### 2. Inheritance
Class `AnggotaPremium` mewarisi semua atribut dan method dari class `Anggota` menggunakan kata kunci `extends`. Constructor `AnggotaPremium` memanggil `super()` untuk menginisialisasi atribut parent.

### 3. Polymorphism
Method `tampilInfo()` didefinisikan di class `Anggota` dan di-override di `AnggotaPremium`. Ketika method dipanggil via variabel bertipe `Anggota`, Java secara otomatis menjalankan versi yang sesuai dengan tipe objek sesungguhnya.

### 4. Error Handling
Program menggunakan blok `try-catch` untuk menangani berbagai jenis exception:
- `NumberFormatException` → input bukan angka
- `IllegalArgumentException` → validasi logika bisnis
- `IllegalStateException` → kondisi tidak valid
- `ArrayIndexOutOfBoundsException` → array penuh

---

## Demo Program

```
╔══════════════════════════════════════╗
║     SISTEM MANAJEMEN PERPUSTAKAAN    ║
║       UNISKA Banjarmasin - 2025      ║
╠══════════════════════════════════════╣
║  1. Manajemen Buku                   ║
║  2. Manajemen Anggota                ║
║  3. Peminjaman & Pengembalian        ║
║  4. Laporan                          ║
║  0. Keluar                           ║
╚══════════════════════════════════════╝
Pilih menu: _
```

---

*Dibuat oleh: [Syamsul Maa'rif] | NPM: [2410010494] | Kelas: [4B]*
