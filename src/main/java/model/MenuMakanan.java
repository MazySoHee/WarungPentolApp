package model;

public class MenuMakanan {
    private int id;
    private String nama;
    private double harga;
    private Kategori kategori; // Relasi ke Kategori

    // Constructor kosong
    public MenuMakanan() {
    }

    // Constructor dengan semua parameter (Overloading)
    public MenuMakanan(int id, String nama, double harga, Kategori kategori) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public double getHarga() { return harga; }
    public void setHarga(double harga) { this.harga = harga; }
    public Kategori getKategori() { return kategori; }
    public void setKategori(Kategori kategori) { this.kategori = kategori; }
    
    @Override
    public String toString() {
        return nama; // Yang ditampilkan di ComboBox adalah nama menu
    }
}