package web_service.web_service_training.model;

public class Course {
    // Ini buat menyimpan ID unik dari setiap mata kuliah
    private int id;

    // Nama mata kuliah (contoh: Pemrograman Mobile)
    private String name;

    // Kode mata kuliah (contoh: CS301)
    private String code;

    // Jumlah SKS dari mata kuliah
    private int credit;

    // Constructor kosong → wajib ada biar data dari JSON bisa dibaca sama Spring
    public Course() {}

    // Constructor lengkap → dipakai kalau kita mau langsung buat objek course lengkap
    public Course(int id, String name, String code, int credit) {
        this.id = id;              // Set ID mata kuliah
        this.name = name;          // Set nama mata kuliah
        this.code = code;          // Set kode mata kuliah
        this.credit = credit;      // Set jumlah SKS
    }

    // Getter dan Setter di bawah ini dipakai untuk mengambil (get) dan mengubah (set) data

    public int getId() {
        return id; // Ambil nilai ID
    }

    public void setId(int id) {
        this.id = id; // Ubah nilai ID
    }

    public String getName() {
        return name; // Ambil nama mata kuliah
    }

    public void setName(String name) {
        this.name = name; // Ubah nama mata kuliah
    }

    public String getCode() {
        return code; // Ambil kode mata kuliah
    }

    public void setCode(String code) {
        this.code = code; // Ubah kode mata kuliah
    }

    public int getCredit() {
        return credit; // Ambil jumlah SKS
    }

    public void setCredit(int credit) {
        this.credit = credit; // Ubah jumlah SKS
    }
}
