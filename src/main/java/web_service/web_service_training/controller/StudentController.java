package web_service.web_service_training.controller;

import org.springframework.web.bind.annotation.*;
import web_service.web_service_training.model.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    // Tempat buat nyimpen semua data student (sementara, belum pakai database)
    private List<Student> students = new ArrayList<>();

    // Buat ngasih ID otomatis ke setiap student baru
    private int currentId = 1;

    // CREATE (POST) → buat nambah data student baru
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        // Kasih ID otomatis ke student yang baru
        student.setId(currentId++);
        // Tambahin student ke dalam list
        students.add(student);
        // Balikin data student yang baru dibuat
        return student;
    }

    // READ ALL (GET) → buat ngambil semua data student
    @GetMapping
    public List<Student> getAllStudents() {
        // Balikin semua data student yang udah ada
        return students;
    }

    // READ BY ID (GET) → buat ngambil data student berdasarkan ID (pakai path)
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        // Cari student yang ID-nya sama kayak yang diminta
        Optional<Student> student = students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
        // Kalau ketemu, balikin datanya. Kalau nggak, balikin null
        return student.orElse(null);
    }

    // READ BY PARAM (GET) → buat ngambil data student pakai parameter (contoh tambahan)
    @GetMapping("/param")
    public Student getStudentByIdParam(@RequestParam int id, @RequestParam String name) {
        // Cari student yang ID-nya sama (parameter name cuma contoh aja)
        Optional<Student> student = students.stream()
                .filter(s -> s.getId() == id)
                .findFirst();
        // Balikin data student kalau ketemu, kalau nggak ya null
        return student.orElse(null);
    }

    // UPDATE (PUT) → buat ngedit data student berdasarkan ID
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        // Cek satu-satu student di list
        for (Student student : students) {
            if (student.getId() == id) {
                // Kalau ketemu, ubah datanya sesuai yang baru
                student.setName(updatedStudent.getName());
                student.setAge(updatedStudent.getAge());
                // Balikin data student yang udah di-update
                return student;
            }
        }
        // Kalau ID-nya nggak ada, balikin null
        return null;
    }

    // DELETE (DELETE) → buat hapus data student berdasarkan ID
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        // Hapus student yang ID-nya sama
        boolean removed = students.removeIf(s -> s.getId() == id);
        // Balikin pesan berhasil atau gagal hapus
        return removed ? "Student deleted successfully." : "Student not found.";
    }
}
