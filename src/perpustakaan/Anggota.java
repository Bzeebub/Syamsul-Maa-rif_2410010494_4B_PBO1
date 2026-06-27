package perpustakaan;

// ===== POIN: Class =====
public class Anggota {

    // ===== POIN: Atribut + Encapsulation (private) =====
    private final String idAnggota;
    private String nama;
    private String alamat;
    private String noTelp;
    private int jumlahPinjam;

    // ===== POIN: Constructor =====
    public Anggota(String idAnggota, String nama, String alamat, String noTelp) {
        this.idAnggota = idAnggota;
        this.nama = nama;
        this.alamat = alamat;
        this.noTelp = noTelp;
        this.jumlahPinjam = 0;
    }

    // ===== POIN: Accessor (Getter) =====
    public String getIdAnggota() { return idAnggota; }
    public String getNama()      { return nama; }
    public String getAlamat()    { return alamat; }
    public String getNoTelp()    { return noTelp; }
    public int getJumlahPinjam() { return jumlahPinjam; }

    // ===== POIN: Mutator (Setter) =====
    public void setNama(String nama)       { this.nama = nama; }
    public void setAlamat(String alamat)   { this.alamat = alamat; }
    public void setNoTelp(String noTelp)   { this.noTelp = noTelp; }
    public void tambahPinjam()             { this.jumlahPinjam++; }
    public void kurangPinjam()             { if (jumlahPinjam > 0) jumlahPinjam--; }

    // ===== POIN: Polymorphism - method tampilInfo() di-override child class =====
    public String tampilInfo() {
        return String.format(
            "ID: %-8s | Nama: %-20s | Telp: %-13s | Pinjaman: %d",
            idAnggota, nama, noTelp, jumlahPinjam
        );
    }

    @Override
    public String toString() {
        return tampilInfo();
    }
}
