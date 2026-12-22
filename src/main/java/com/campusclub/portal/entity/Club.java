package com.campusclub.portal.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "clubs")
public class Club {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clubId;
    @Column(nullable = false, length = 120) private String clubName;
    @Column(nullable = false, length = 60) private String category;
    @Column(nullable = false, length = 120) private String facultyCoordinator;
    @Column(nullable = false) private Integer maximumMembers;
    @Column(nullable = false, length = 1000) private String description;

    @ManyToMany(mappedBy = "clubs")
    private Set<Student> students = new HashSet<>();

    protected Club() {}
    public Club(String clubName, String category, String facultyCoordinator, Integer maximumMembers, String description) {
        this.clubName = clubName; this.category = category; this.facultyCoordinator = facultyCoordinator;
        this.maximumMembers = maximumMembers; this.description = description;
    }
    public Long getClubId() { return clubId; }
    public String getClubName() { return clubName; }
    public void setClubName(String v) { clubName = v; }
    public String getCategory() { return category; }
    public void setCategory(String v) { category = v; }
    public String getFacultyCoordinator() { return facultyCoordinator; }
    public void setFacultyCoordinator(String v) { facultyCoordinator = v; }
    public Integer getMaximumMembers() { return maximumMembers; }
    public void setMaximumMembers(Integer v) { maximumMembers = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { description = v; }
    public Set<Student> getStudents() { return students; }
}
