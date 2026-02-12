package com.example.demo.student;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> findAll() {
        return repository.findAll(Sort.by("lastName").ascending().and(Sort.by("firstName").ascending()));
    }

    public Student save(Student student) {
        return repository.save(student);
    }

    public Student findById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Student update(Long id, Student updated) {
        Student existing = findById(id);
        existing.setStudentId(updated.getStudentId());
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        existing.setYear(updated.getYear());
        existing.setGpa(updated.getGpa());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public long count() {
        return repository.count();
    }

    public double averageGpa() {
        return repository.findAll().stream()
                .mapToDouble(student -> student.getGpa() == null ? 0.0 : student.getGpa())
                .average()
                .orElse(0.0);
    }
}
