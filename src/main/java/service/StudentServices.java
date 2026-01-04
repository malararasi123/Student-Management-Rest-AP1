package service;

import java.util.List;

import org.springframework.stereotype.Service;

import model.Student;
import repository.StudentRepository;

@Service
public class StudentServices {

    private final StudentRepository repo;

    public StudentServices(StudentRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public Student createStudent(Student student) {
        if (repo.findByEmail(student.getEmail()).isPresent()) {
            throw new StudentException("Email already exists");
        }
        return repo.save(student);
    }

    // READ ALL
    public List<Student> getAllStudents() {
        List<Student> students = repo.findAll();
        if (students.isEmpty()) {
            throw new StudentException("No students found");
        }
        return students;
    }

    // SEARCH
    public List<Student> searchStudents(String department, Integer year) {

        if (department != null && year != null) {
            return repo.findByDepartmentAndYear(department, year);
        }

        if (department != null) {
            return repo.findByDepartment(department);
        }

        if (year != null) {
            return repo.findByYear(year);
        }

        return getAllStudents();
    }

    // UPDATE
    public Student updateStudent(Long id, Student newData) {

        Student existing = repo.findById(id)
                .orElseThrow(() -> new StudentException("Student not found with id: " + id));

        if (newData.getName() != null)
            existing.setName(newData.getName());

        if (newData.getAge() != null)
            existing.setAge(newData.getAge());

        if (newData.getDepartment() != null)
            existing.setDepartment(newData.getDepartment());

        if (newData.getYear() != null)
            existing.setYear(newData.getYear());

        return repo.save(existing);
    }

    // DELETE
    public void deleteStudent(Long id) {
        if (!repo.existsById(id)) {
            throw new StudentException("Student not found with id: " + id);
        }
        repo.deleteById(id);
    }

    // ✅ INNER CUSTOM EXCEPTION (COMBINED)
    @SuppressWarnings("serial")
	public static class StudentException extends RuntimeException {
        public StudentException(String message) {
            super(message);
        }
    }
}
