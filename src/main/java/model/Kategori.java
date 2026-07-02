package model;

public class Kategori {
    // Atributnya sama persis dengan kolom di tabel database
    private int id;
    private String nama;

    // Constructor 1: Kosong (biar bisa bikin objek baru)
    public Kategori() {
    }

    // Constructor 2: Overloading (untuk membuat objek sambil langsung isi data)
    public Kategori(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // Getter dan Setter (biar data bisa diambil dan diubah)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
}