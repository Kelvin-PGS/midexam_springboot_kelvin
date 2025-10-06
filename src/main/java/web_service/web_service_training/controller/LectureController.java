package web_service.web_service_training.controller;

import org.springframework.web.bind.annotation.*;
import web_service.web_service_training.model.Lecture;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/lectures")
public class LectureController {

    // Tempat buat nyimpen semua data lecture (kayak database sementara)
    private List<Lecture> lectures = new ArrayList<>();

    // Buat ngasih ID otomatis ke setiap lecture baru
    private int currentId = 1;

    // CREATE (POST) = buat nambah data lecture baru
    @PostMapping
    public Lecture createLecture(@RequestBody Lecture lecture) {
        // Kasih ID otomatis ke lecture yang baru
        lecture.setId(currentId++);
        // Masukin lecture baru ke daftar lectures
        lectures.add(lecture);
        // Balikin data lecture yang baru dibuat
        return lecture;
    }

    // READ ALL (GET) = buat ngambil semua data lecture
    @GetMapping
    public List<Lecture> getAllLectures() {
        // Balikin semua data lecture yang ada di list
        return lectures;
    }

    // READ BY ID (GET) = buat ngambil data lecture berdasarkan ID-nya
    @GetMapping("/{id}")
    public Lecture getLectureById(@PathVariable int id) {
        // Cari lecture yang ID-nya sama kayak yang diminta
        Optional<Lecture> lecture = lectures.stream()
                .filter(l -> l.getId() == id)
                .findFirst();
        // Kalau ketemu, balikin datanya, kalau nggak ketemu balikin null
        return lecture.orElse(null);
    }

    // UPDATE (PUT) = buat ngedit data lecture yang udah ada
    @PutMapping("/{id}")
    public Lecture updateLecture(@PathVariable int id, @RequestBody Lecture updatedLecture) {
        // Loop buat nyari lecture yang ID-nya sama
        for (Lecture lecture : lectures) {
            if (lecture.getId() == id) {
                // Ganti nama dan departemen sesuai data baru
                lecture.setName(updatedLecture.getName());
                lecture.setDepartment(updatedLecture.getDepartment());
                // Balikin data lecture yang udah diperbarui
                return lecture;
            }
        }
        // Kalau ID-nya nggak ketemu, balikin null
        return null;
    }

    // DELETE (DELETE) = buat hapus data lecture berdasarkan ID
    @DeleteMapping("/{id}")
    public String deleteLecture(@PathVariable int id) {
        // Hapus lecture yang punya ID sesuai
        boolean removed = lectures.removeIf(l -> l.getId() == id);
        // Kasih info apakah berhasil dihapus atau nggak
        return removed ? "Lecture deleted successfully." : "Lecture not found.";
    }
}
