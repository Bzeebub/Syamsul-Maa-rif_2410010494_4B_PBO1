package perpustakaan;

// ===== POIN: Class =====
public class Peminjaman {

    // ===== POIN: Atribut + Encapsulation =====
    private final String idPeminjaman;
    private final Anggota anggota;
    private final Buku buku;
    private final String tanggalPinjam;
    private String tanggalKembali;
    private boolean sudahDikembalikan;

    // ===== POIN: Constructor =====
    public Peminjaman(String idPeminjaman, Anggota anggota,
                      Buku buku, String tanggalPinjam) {
        this.idPeminjaman      = idPeminjaman;
        this.anggota           = anggota;
        this.buku              = buku;
        this.tanggalPinjam     = tanggalPinjam;
        this.tanggalKembali    = "-";
        this.sudahDikembalikan = false;
    }

    // ===== POIN: Accessor =====
    public String getIdPeminjaman()      { return idPeminjaman; }
    public Anggota getAnggota()          { return anggota; }
    public Buku getBuku()                { return buku; }
    public String getTanggalPinjam()     { return tanggalPinjam; }
    public String getTanggalKembali()    { return tanggalKembali; }
    public boolean isSudahDikembalikan() { return sudahDikembalikan; }

    // ===== POIN: Mutator =====
    public void setTanggalKembali(String tgl) { this.tanggalKembali = tgl; }
    public void setSudahDikembalikan(boolean b) { this.sudahDikembalikan = b; }

    public String tampilInfo() {
        return String.format(
            "ID: %-6s | Anggota: %-20s | Buku: %-30s | Pinjam: %-10s | Kembali: %-10s | %s",
            idPeminjaman, anggota.getNama(), buku.getJudul(),
            tanggalPinjam, tanggalKembali,
            sudahDikembalikan ? "SELESAI" : "AKTIF"
        );
    }

    @Override
    public String toString() { return tampilInfo(); }
}
