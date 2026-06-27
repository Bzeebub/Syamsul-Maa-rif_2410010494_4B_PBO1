package perpustakaan;

// ===== POIN: Class =====
public class Buku {

    // ===== POIN: Atribut + Encapsulation =====
    private final String kodeBuku;
    private String judul;
    private String pengarang;
    private String kategori;
    private final int tahunTerbit;
    private boolean tersedia;

    // ===== POIN: Constructor =====
    public Buku(String kodeBuku, String judul, String pengarang,
                String kategori, int tahunTerbit) {
        this.kodeBuku    = kodeBuku;
        this.judul       = judul;
        this.pengarang   = pengarang;
        this.kategori    = kategori;
        this.tahunTerbit = tahunTerbit;
        this.tersedia    = true;
    }

    // ===== POIN: Accessor =====
    public String getKodeBuku()   { return kodeBuku; }
    public String getJudul()      { return judul; }
    public String getPengarang()  { return pengarang; }
    public String getKategori()   { return kategori; }
    public int getTahunTerbit()   { return tahunTerbit; }
    public boolean isTersedia()   { return tersedia; }

    // ===== POIN: Mutator =====
    public void setJudul(String judul)           { this.judul = judul; }
    public void setPengarang(String pengarang)   { this.pengarang = pengarang; }
    public void setKategori(String kategori)     { this.kategori = kategori; }
    public void setTersedia(boolean tersedia)    { this.tersedia = tersedia; }

    // ===== POIN: Polymorphism - bisa di-override =====
    public String tampilInfo() {
        return String.format(
            "Kode: %-6s | %-30s | %-20s | %-12s | %d | %s",
            kodeBuku, judul, pengarang, kategori, tahunTerbit,
            tersedia ? "TERSEDIA" : "DIPINJAM"
        );
    }

    @Override
    public String toString() {
        return tampilInfo();
    }
}
