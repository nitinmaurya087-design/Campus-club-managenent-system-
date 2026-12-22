package com.campusclub.portal.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "students", uniqueConstraints = @UniqueConstraint(name = "uk_student_email", columnNames = "email"))
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    @Column(nullable = false, length = 120) private String studentName;
    @Column(nullable = false, length = 180) private String email;
    @Column(nullable = false) private String password;
    @Column(nullable = false, length = 120) private String course;
    @Column(nullable = false, length = 40) private String yearOfStudy;

    @ManyToMany
    @JoinTable(name = "student_club",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "club_id"),
        uniqueConstraints = @UniqueConstraint(name = "uk_student_club", columnNames = {"student_id", "club_id"}))
    private Set<Club> clubs = new HashSet<>();

    protected Student() {}
    public Student(String studentName, String email, String password, String course, String yearOfStudy) {
        this.studentName = studentName; this.email = email; this.password = password;
        this.course = course; this.yearOfStudy = yearOfStudy;
    }
    public void addClub(Club club) { clubs.add(club); club.getStudents().add(this); }
    public void removeClub(Club club) { clubs.remove(club); club.getStudents().remove(this); }
    public Long getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String v) { studentName = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { email = v; }
    public String getPassword() { return password; }
    public void setPassword(String v) { password = v; }
    public String getCourse() { return course; }
    public void setCourse(String v) { course = v; }
    public String getYearOfStudy() { return yearOfStudy; }
    public void setYearOfStudy(String v) { yearOfStudy = v; }
    public Set<Club> getClubs() { return clubs; }
}
