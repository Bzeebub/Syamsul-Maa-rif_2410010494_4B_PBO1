package perpustakaan;

import java.util.Scanner;

// ===== POIN: Object (instansiasi semua class di sini) =====
public class SistemPerpustakaan {

    // ===== POIN: Array =====
    static Buku[]       daftarBuku      = new Buku[100];
    static Anggota[]    daftarAnggota   = new Anggota[100];
    static Peminjaman[] daftarPeminjaman = new Peminjaman[100];

    static int jumlahBuku       = 0;
    static int jumlahAnggota    = 0;
    static int jumlahPeminjaman = 0;

    // ===== POIN: IO Sederhana =====
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        isiDataAwal(); // data sampel awal

        boolean jalan = true;
        // ===== POIN: Perulangan =====
        while (jalan) {
            tampilMenu();
            // ===== POIN: IO Sederhana + Error Handling =====
            try {
                System.out.print("Pilih menu: ");
                int pilihan = Integer.parseInt(input.nextLine().trim());

                // ===== POIN: Seleksi =====
                switch (pilihan) {
                    case 1:  menuBuku(); break;
                    case 2:  menuAnggota(); break;
                    case 3:  menuPeminjaman(); break;
                    case 4:  menuLaporan(); break;
                    case 0:  System.out.println("\n  Terima kasih! Sampai jumpa.\n"); jalan = false; break;
                    default: System.out.println("  [!] Pilihan tidak tersedia!\n");
                }
            } catch (NumberFormatException e) {
                // ===== POIN: Error Handling =====
                System.out.println("  [ERROR] Input harus berupa angka! " + e.getMessage() + "\n");
            } catch (Exception e) {
                System.out.println("  [ERROR] Terjadi kesalahan: " + e.getMessage() + "\n");
            }
        }
        input.close();
    }

    // ==================== MENU UTAMA ====================
    static void tampilMenu() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║     SISTEM MANAJEMEN PERPUSTAKAAN    ║");
        System.out.println("║       UNISKA Banjarmasin - 2025      ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1. Manajemen Buku                   ║");
        System.out.println("║  2. Manajemen Anggota                ║");
        System.out.println("║  3. Peminjaman & Pengembalian        ║");
        System.out.println("║  4. Laporan                          ║");
        System.out.println("║  0. Keluar                           ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    // ==================== MENU BUKU ====================
    static void menuBuku() {
        boolean loop = true;
        while (loop) {
            System.out.println("\n--- MANAJEMEN BUKU ---");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Tampil Semua Buku");
            System.out.println("3. Cari Buku");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            try {
                int p = Integer.parseInt(input.nextLine().trim());
                switch (p) {
                    case 1:  tambahBuku(); break;
                    case 2:  tampilSemuaBuku(); break;
                    case 3:  cariBuku(); break;
                    case 0:  loop = false; break;
                    default: System.out.println("[!] Pilihan tidak ada.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukkan angka! " + e.getMessage());
            }
        }
    }

    static void tambahBuku() {
        // ===== POIN: Error Handling input tidak valid =====
        try {
            System.out.println("\n=== TAMBAH BUKU ===");
            System.out.print("Kode Buku  : "); String kode = input.nextLine().trim();
            System.out.print("Judul      : "); String judul = input.nextLine().trim();
            System.out.print("Pengarang  : "); String pengarang = input.nextLine().trim();
            System.out.print("Kategori   : "); String kategori = input.nextLine().trim();
            System.out.print("Tahun Terbit: ");
            int tahun = Integer.parseInt(input.nextLine().trim());

            if (kode.isEmpty() || judul.isEmpty()) {
                throw new IllegalArgumentException("Kode dan Judul tidak boleh kosong!");
            }
            // ===== POIN: Seleksi - cek kode duplikat =====
            for (int i = 0; i < jumlahBuku; i++) {
                if (daftarBuku[i].getKodeBuku().equalsIgnoreCase(kode)) {
                    throw new IllegalArgumentException("Kode buku sudah ada!");
                }
            }

            // ===== POIN: Object =====
            daftarBuku[jumlahBuku++] = new Buku(kode, judul, pengarang, kategori, tahun);
            System.out.println("[OK] Buku berhasil ditambahkan!");
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Tahun harus angka! " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("[ERROR] Data buku penuh! " + e.getMessage());
        }
    }

    static void tampilSemuaBuku() {
        System.out.println("\n=== DAFTAR BUKU ===");
        // ===== POIN: Seleksi =====
        if (jumlahBuku == 0) {
            System.out.println("  Belum ada data buku.");
            return;
        }
        // ===== POIN: Perulangan =====
        for (int i = 0; i < jumlahBuku; i++) {
            System.out.println((i+1) + ". " + daftarBuku[i].tampilInfo());
        }
    }

    static void cariBuku() {
        System.out.print("Masukkan judul/kode yang dicari: ");
        String keyword = input.nextLine().trim().toLowerCase();
        boolean ditemukan = false;
        // ===== POIN: Perulangan + Seleksi =====
        for (int i = 0; i < jumlahBuku; i++) {
            if (daftarBuku[i].getJudul().toLowerCase().contains(keyword)
                    || daftarBuku[i].getKodeBuku().toLowerCase().contains(keyword)) {
                System.out.println("  " + daftarBuku[i].tampilInfo());
                ditemukan = true;
            }
        }
        if (!ditemukan) System.out.println("  Buku tidak ditemukan.");
    }

    // ==================== MENU ANGGOTA ====================
    static void menuAnggota() {
        boolean loop = true;
        while (loop) {
            System.out.println("\n--- MANAJEMEN ANGGOTA ---");
            System.out.println("1. Tambah Anggota Biasa");
            System.out.println("2. Tambah Anggota Premium");
            System.out.println("3. Tampil Semua Anggota");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            try {
                int p = Integer.parseInt(input.nextLine().trim());
                switch (p) {
                    case 1:  tambahAnggota(false); break;
                    case 2:  tambahAnggota(true); break;
                    case 3:  tampilSemuaAnggota(); break;
                    case 0:  loop = false; break;
                    default: System.out.println("[!] Pilihan tidak ada.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukkan angka! " + e.getMessage());
            }
        }
    }

    static void tambahAnggota(boolean premium) {
        try {
            System.out.println("\n=== TAMBAH ANGGOTA " + (premium ? "PREMIUM" : "BIASA") + " ===");
            System.out.print("ID Anggota : "); String id = input.nextLine().trim();
            System.out.print("Nama       : "); String nama = input.nextLine().trim();
            System.out.print("Alamat     : "); String alamat = input.nextLine().trim();
            System.out.print("No. Telp   : "); String telp = input.nextLine().trim();

            if (id.isEmpty() || nama.isEmpty()) {
                throw new IllegalArgumentException("ID dan Nama tidak boleh kosong!");
            }

            // ===== POIN: Seleksi - cek id duplikat =====
            for (int i = 0; i < jumlahAnggota; i++) {
                if (daftarAnggota[i].getIdAnggota().equalsIgnoreCase(id)) {
                    throw new IllegalArgumentException("ID anggota sudah terdaftar!");
                }
            }

            // ===== POIN: Inheritance + Polymorphism =====
            if (premium) {
                System.out.print("Tgl Expired: "); String expired = input.nextLine().trim();
                daftarAnggota[jumlahAnggota++] = new AnggotaPremium(id, nama, alamat, telp, expired);
            } else {
                daftarAnggota[jumlahAnggota++] = new Anggota(id, nama, alamat, telp);
            }
            System.out.println("[OK] Anggota berhasil ditambahkan!");
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("[ERROR] Data anggota penuh! " + e.getMessage());
        }
    }

    static void tampilSemuaAnggota() {
        System.out.println("\n=== DAFTAR ANGGOTA ===");
        if (jumlahAnggota == 0) { System.out.println("  Belum ada data anggota."); return; }
        // ===== POIN: Perulangan + Polymorphism (tampilInfo() beda hasil sesuai tipe) =====
        for (int i = 0; i < jumlahAnggota; i++) {
            System.out.println((i+1) + ". " + daftarAnggota[i].tampilInfo()); // Polymorphism!
        }
    }

    // ==================== MENU PEMINJAMAN ====================
    static void menuPeminjaman() {
        boolean loop = true;
        while (loop) {
            System.out.println("\n--- PEMINJAMAN & PENGEMBALIAN ---");
            System.out.println("1. Pinjam Buku");
            System.out.println("2. Kembalikan Buku");
            System.out.println("3. Tampil Semua Peminjaman");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");
            try {
                int p = Integer.parseInt(input.nextLine().trim());
                switch (p) {
                    case 1:  pinjamBuku(); break;
                    case 2:  kembalikanBuku(); break;
                    case 3:  tampilSemuaPeminjaman(); break;
                    case 0:  loop = false; break;
                    default: System.out.println("[!] Pilihan tidak ada.");
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Masukkan angka! " + e.getMessage());
            }
        }
    }

    static void pinjamBuku() {
        try {
            System.out.println("\n=== PINJAM BUKU ===");
            System.out.print("ID Anggota  : "); String idA = input.nextLine().trim();
            System.out.print("Kode Buku   : "); String kodeB = input.nextLine().trim();
            System.out.print("Tgl Pinjam  : "); String tgl = input.nextLine().trim();

            // Cari anggota
            Anggota anggota = null;
            for (int i = 0; i < jumlahAnggota; i++) {
                if (daftarAnggota[i].getIdAnggota().equalsIgnoreCase(idA)) {
                    anggota = daftarAnggota[i]; break;
                }
            }
            if (anggota == null) throw new IllegalArgumentException("Anggota tidak ditemukan!");

            // Cari buku
            Buku buku = null;
            for (int i = 0; i < jumlahBuku; i++) {
                if (daftarBuku[i].getKodeBuku().equalsIgnoreCase(kodeB)) {
                    buku = daftarBuku[i]; break;
                }
            }
            if (buku == null) throw new IllegalArgumentException("Buku tidak ditemukan!");

            // ===== POIN: Seleksi - cek ketersediaan buku =====
            if (!buku.isTersedia()) {
                throw new IllegalStateException("Buku sedang dipinjam anggota lain!");
            }

            String idPinjam = "P" + String.format("%04d", jumlahPeminjaman + 1);
            daftarPeminjaman[jumlahPeminjaman++] = new Peminjaman(idPinjam, anggota, buku, tgl);

            // Update status
            buku.setTersedia(false);
            anggota.tambahPinjam();
            System.out.println("[OK] Peminjaman berhasil! ID: " + idPinjam);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("[ERROR] " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("[ERROR] Data peminjaman penuh! " + e.getMessage());
        }
    }

    static void kembalikanBuku() {
        try {
            System.out.print("Masukkan ID Peminjaman: "); String idP = input.nextLine().trim();
            System.out.print("Tanggal Kembali       : "); String tgl = input.nextLine().trim();

            Peminjaman p = null;
            for (int i = 0; i < jumlahPeminjaman; i++) {
                if (daftarPeminjaman[i].getIdPeminjaman().equalsIgnoreCase(idP)) {
                    p = daftarPeminjaman[i]; break;
                }
            }
            if (p == null) throw new IllegalArgumentException("ID Peminjaman tidak ditemukan!");
            if (p.isSudahDikembalikan()) throw new IllegalStateException("Buku sudah pernah dikembalikan!");

            p.setTanggalKembali(tgl);
            p.setSudahDikembalikan(true);
            p.getBuku().setTersedia(true);
            p.getAnggota().kurangPinjam();
            System.out.println("[OK] Pengembalian berhasil!");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    static void tampilSemuaPeminjaman() {
        System.out.println("\n=== DAFTAR PEMINJAMAN ===");
        if (jumlahPeminjaman == 0) { System.out.println("  Belum ada data peminjaman."); return; }
        for (int i = 0; i < jumlahPeminjaman; i++) {
            System.out.println((i+1) + ". " + daftarPeminjaman[i].tampilInfo());
        }
    }

    // ==================== LAPORAN ====================
    static void menuLaporan() {
        System.out.println("\n=== LAPORAN PERPUSTAKAAN ===");
        int bukuTersedia = 0, bukuDipinjam = 0;
        // ===== POIN: Perulangan + Seleksi =====
        for (int i = 0; i < jumlahBuku; i++) {
            if (daftarBuku[i].isTersedia()) bukuTersedia++;
            else bukuDipinjam++;
        }
        int peminjamanAktif = 0, peminjamanSelesai = 0;
        for (int i = 0; i < jumlahPeminjaman; i++) {
            if (!daftarPeminjaman[i].isSudahDikembalikan()) peminjamanAktif++;
            else peminjamanSelesai++;
        }

        System.out.println("Total Buku          : " + jumlahBuku);
        System.out.println("  - Tersedia        : " + bukuTersedia);
        System.out.println("  - Dipinjam        : " + bukuDipinjam);
        System.out.println("Total Anggota       : " + jumlahAnggota);
        System.out.println("Total Peminjaman    : " + jumlahPeminjaman);
        System.out.println("  - Aktif           : " + peminjamanAktif);
        System.out.println("  - Selesai         : " + peminjamanSelesai);
    }

    // ===== Data sampel awal supaya langsung bisa dicoba =====
    static void isiDataAwal() {
        daftarBuku[jumlahBuku++] = new Buku("B001", "Pemrograman Java Dasar", "Budi Santoso", "Teknologi", 2020);
        daftarBuku[jumlahBuku++] = new Buku("B002", "Algoritma dan Struktur Data", "Siti Rahayu", "Teknologi", 2019);
        daftarBuku[jumlahBuku++] = new Buku("B003", "Kalkulus 1", "Ahmad Fauzi", "Matematika", 2021);

        daftarAnggota[jumlahAnggota++] = new Anggota("A001", "Muhammad Iqbal", "Jl. Flamboyan No.5", "081234567890");
        daftarAnggota[jumlahAnggota++] = new AnggotaPremium("A002", "Siti Khadijah", "Jl. Ahmad Yani No.10", "085678901234", "2025-12-31");
    }
}