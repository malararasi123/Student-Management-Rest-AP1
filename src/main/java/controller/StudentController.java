package controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import model.Student;
import service.StudentServices;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentServices service;

    public StudentController(StudentServices service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public Student create(@RequestBody Student student) {
        return service.createStudent(student);
    }

    // READ ALL
    @GetMapping
    public List<Student> getAll() {
        return service.getAllStudents();
    }

    // SEARCH (department / year)
    @GetMapping("/search")
    public List<Student> search(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Integer year) {

        return service.searchStudents(department, year);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id,
                          @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Student deleted successfully";
    }

    // ✅ EXCEPTION HANDLER (INNER EXCEPTION)
    @ExceptionHandler(StudentServices.StudentException.class)
    public ResponseEntity<Map<String, String>> handleStudentException(
            StudentServices.StudentException ex) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", ex.getMessage()));
    }
}
