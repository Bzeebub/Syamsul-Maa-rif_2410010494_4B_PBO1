package perpustakaan;

// ===== POIN: Inheritance =====
public class AnggotaPremium extends Anggota {

    private int batasMaxPinjam;
    private String tanggalExpired;

    // ===== POIN: Constructor child class =====
    public AnggotaPremium(String idAnggota, String nama, String alamat,
                          String noTelp, String tanggalExpired) {
        super(idAnggota, nama, alamat, noTelp); // memanggil constructor parent
        this.batasMaxPinjam = 10; // premium bisa pinjam lebih banyak
        this.tanggalExpired = tanggalExpired;
    }

    public int getBatasMaxPinjam()       { return batasMaxPinjam; }
    public String getTanggalExpired()    { return tanggalExpired; }
    public void setBatasMaxPinjam(int b) { this.batasMaxPinjam = b; }
    public void setTanggalExpired(String t) { this.tanggalExpired = t; }

    // ===== POIN: Polymorphism - Override method tampilInfo() =====
    @Override
    public String tampilInfo() {
        return String.format(
            "[PREMIUM] ID: %-8s | Nama: %-20s | Telp: %-13s | Pinjaman: %d/%d | Expired: %s",
            getIdAnggota(), getNama(), getNoTelp(),
            getJumlahPinjam(), batasMaxPinjam, tanggalExpired
        );
    }
}
