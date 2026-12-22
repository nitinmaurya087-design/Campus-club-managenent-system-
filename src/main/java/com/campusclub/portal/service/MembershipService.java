package com.campusclub.portal.service;

import com.campusclub.portal.entity.Club;
import com.campusclub.portal.entity.Student;
import com.campusclub.portal.repository.ClubRepository;
import com.campusclub.portal.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class MembershipService {
    private final StudentRepository students;
    private final ClubRepository clubs;
    public MembershipService(StudentRepository students, ClubRepository clubs) { this.students = students; this.clubs = clubs; }
    @Transactional(readOnly = true)
    public List<Club> clubsFor(Student student) { student.getClubs().forEach(c -> c.getStudents().size()); return new ArrayList<>(student.getClubs()); }
    @Transactional
    public List<Club> confirm(long studentId, Collection<Long> ids) {
        Student student = students.findById(studentId).orElseThrow(() -> new IllegalArgumentException("Student not found"));
        List<Club> selected = clubs.findAllById(ids);
        if (selected.size() != new HashSet<>(ids).size()) throw new IllegalArgumentException("One or more selected clubs no longer exist");
        for (Club club : selected) {
            if (student.getClubs().contains(club)) throw new IllegalArgumentException("You are already a member of " + club.getClubName());
            if (club.getStudents().size() >= club.getMaximumMembers()) throw new IllegalArgumentException(club.getClubName() + " is at capacity");
        }
        selected.forEach(student::addClub);
        return selected;
    }
    public List<Map<String,Object>> toViews(Collection<Club> clubs) {
        return clubs.stream().map(c -> {
            Map<String,Object> v = new LinkedHashMap<>();
            v.put("id", c.getClubId()); v.put("name", c.getClubName()); v.put("category", c.getCategory());
            v.put("coordinator", c.getFacultyCoordinator()); v.put("description", c.getDescription());
            v.put("members", c.getStudents().size()); v.put("max", c.getMaximumMembers());
            return v;
        }).collect(Collectors.toList());
    }
}
