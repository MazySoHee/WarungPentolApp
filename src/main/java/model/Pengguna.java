package model;

public class Pengguna {
    // Atribut: sesuai dengan kolom di tabel pengguna
    private int id;
    private String username;
    private String password;

    // Constructor 1: Kosong (untuk instance baru)
    public Pengguna() {
    }

    // Constructor 2: Overloading (untuk langsung isi data)
    public Pengguna(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // Getter dan Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
