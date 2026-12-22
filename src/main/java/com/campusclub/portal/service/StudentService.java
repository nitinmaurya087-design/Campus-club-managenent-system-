package com.campusclub.portal.service;

import com.campusclub.portal.dto.StudentRequest;
import com.campusclub.portal.entity.Student;
import com.campusclub.portal.repository.StudentRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Locale;

@Service
public class StudentService {
    private final StudentRepository students;
    private final PasswordEncoder encoder;
    public StudentService(StudentRepository students, PasswordEncoder encoder) { this.students = students; this.encoder = encoder; }

    @Transactional
    public Student register(StudentRequest request) {
        String email = normalize(request.email());
        if (request.password() == null || request.password().isBlank()) throw new IllegalArgumentException("Password is required");
        if (students.existsByEmailIgnoreCase(email)) throw new IllegalArgumentException("Email is already registered");
        return students.save(new Student(request.studentName().trim(), email, encoder.encode(request.password()),
            request.course().trim(), request.yearOfStudy()));
    }
    public Student authenticate(String email, String password) {
        return students.findByEmailIgnoreCase(normalize(email))
            .filter(s -> encoder.matches(password, s.getPassword()))
            .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
    }
    @Transactional(readOnly = true)
    public List<Student> findAll() { List<Student> result = students.findAll(); result.forEach(s -> s.getClubs().size()); return result; }
    @Transactional(readOnly = true)
    public Student get(long id) {
        Student student = students.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found"));
        student.getClubs().size();
        return student;
    }
    @Transactional
    public Student update(long id, StudentRequest request) {
        Student student = get(id);
        String email = normalize(request.email());
        students.findByEmailIgnoreCase(email).filter(other -> !other.getStudentId().equals(id))
            .ifPresent(other -> { throw new IllegalArgumentException("Email is already registered"); });
        student.setStudentName(request.studentName().trim()); student.setEmail(email);
        student.setCourse(request.course().trim()); student.setYearOfStudy(request.yearOfStudy());
        if (request.password() != null && !request.password().isBlank()) student.setPassword(encoder.encode(request.password()));
        return student;
    }
    @Transactional
    public void delete(long id) { students.delete(get(id)); }
    public static String normalize(String email) { return email.trim().toLowerCase(Locale.ROOT); }
}
