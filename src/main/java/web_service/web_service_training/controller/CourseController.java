package web_service.web_service_training.controller;

import org.springframework.web.bind.annotation.*;
import web_service.web_service_training.model.Course;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    // Ini tempat buat nyimpen semua data course (sementara, belum pakai database)
    private List<Course> courses = new ArrayList<>();

    // Buat ngasih ID otomatis ke setiap course baru
    private int currentId = 1;

    // CREATE (POST) = buat nambah data course baru
    @PostMapping
    public Course createCourse(@RequestBody Course course) {
        // Kasih ID unik otomatis ke course yang baru
        course.setId(currentId++);
        // Masukin course baru ke daftar courses
        courses.add(course);
        // Balikin data course yang baru dibuat
        return course;
    }

    // READ ALL (GET) = buat ngambil semua data course
    @GetMapping
    public List<Course> getAllCourses() {
        // Balikin semua course yang udah ada
        return courses;
    }

    // READ BY ID (GET) = buat ngambil satu course berdasarkan ID
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable int id) {
        // Cari course yang ID-nya sama kayak yang diminta
        Optional<Course> course = courses.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
        // Kalau ketemu, balikin datanya. Kalau nggak, balikin null
        return course.orElse(null);
    }

    // UPDATE (PUT) → buat ngedit course berdasarkan ID
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable int id, @RequestBody Course updatedCourse) {
        // Cek satu-satu course di list
        for (Course course : courses) {
            if (course.getId() == id) {
                // Kalau ketemu, update datanya sesuai yang baru
                course.setName(updatedCourse.getName());
                course.setCode(updatedCourse.getCode());
                course.setCredit(updatedCourse.getCredit());
                // Balikin data course yang udah diperbarui
                return course;
            }
        }
        // Kalau ID-nya nggak ketemu, balikin null
        return null;
    }

    // DELETE (DELETE) = buat hapus course berdasarkan ID
    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable int id) {
        // Hapus course yang ID-nya sama
        boolean removed = courses.removeIf(c -> c.getId() == id);
        // Balikin pesan berhasil atau gagal hapus
        return removed ? "Course deleted successfully." : "Course not found.";
    }
}
