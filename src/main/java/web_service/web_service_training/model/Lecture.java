package web_service.web_service_training.model;

public class Lecture {

    // ID dari setiap dosen
    private int id;

    // Nama dosen
    private String name;

    // Departemen atau tempat dosen itu mengajar
    private String department;

    // Constructor kosong = wajib ada supaya Spring bisa baca data JSON dari Postman
    public Lecture() {
    }
    // Constructor lengkap = dipakai kalau mau langsung buat objek Lecture dengan data lengkap
    public Lecture(int id, String name, String department) {
        this.id = id;                // Set ID dosen
        this.name = name;            // Set nama dosen
        this.department = department;// Set departemen dosen
    }

    // Getter dan Setter di bawah ini digunakan untuk mengambil (get) dan mengubah (set) data

    public int getId() {
        return id; // Ambil ID dosen
    }

    public void setId(int id) {
        this.id = id; // Ubah ID dosen
    }

    public String getName() {
        return name; // Ambil nama dosen
    }

    public void setName(String name) {
        this.name = name; // Ubah nama dosen
    }

    public String getDepartment() {
        return department; // Ambil departemen dosen
    }

    public void setDepartment(String department) {
        this.department = department; // Ubah departemen dosen
    }
}