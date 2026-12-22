package com.campusclub.portal.controller;

import com.campusclub.portal.dto.*;
import com.campusclub.portal.entity.*;
import com.campusclub.portal.service.*;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final StudentService studentService;
    private final ClubService clubService;
    private final MembershipService membershipService;
    public ApiController(StudentService ss, ClubService cs, MembershipService ms) { studentService=ss; clubService=cs; membershipService=ms; }

    @PostMapping("/auth/login")
    public Map<String,Object> login(@RequestBody Map<String,String> body, HttpSession session) {
        Student s = studentService.authenticate(body.getOrDefault("email",""), body.getOrDefault("password",""));
        session.setAttribute("studentId", s.getStudentId()); session.setAttribute("studentName", s.getStudentName());
        return studentView(s);
    }
    @PostMapping("/auth/register")
    public Map<String,Object> register(@Valid @RequestBody StudentRequest request, HttpSession session) {
        Student s = studentService.register(request);
        session.setAttribute("studentId", s.getStudentId()); session.setAttribute("studentName", s.getStudentName());
        return studentView(s);
    }
    @PostMapping("/auth/logout")
    public ResponseEntity<Void> logout(HttpSession session) { session.invalidate(); return ResponseEntity.noContent().build(); }
    @GetMapping("/auth/me")
    public Map<String,Object> me(HttpSession session) { return studentView(studentService.get(currentId(session))); }

    @GetMapping("/clubs")
    public List<Map<String,Object>> clubs() { return membershipService.toViews(clubService.findAll()); }
    @PostMapping("/clubs")
    public Map<String,Object> create(@Valid @RequestBody ClubRequest request) { return membershipService.toViews(List.of(clubService.save(request))).get(0); }
    @PutMapping("/clubs/{id}")
    public Map<String,Object> updateClub(@PathVariable long id, @Valid @RequestBody ClubRequest request) { return membershipService.toViews(List.of(clubService.update(id, request))).get(0); }
    @DeleteMapping("/clubs/{id}")
    public ResponseEntity<Void> deleteClub(@PathVariable long id) { clubService.delete(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/students")
    public List<Map<String,Object>> students() {
        return studentService.findAll().stream().map(this::studentView).collect(Collectors.toList());
    }
    @PutMapping("/students/{id}")
    public Map<String,Object> updateStudent(@PathVariable long id, @Valid @RequestBody StudentRequest request) { return studentView(studentService.update(id, request)); }
    @DeleteMapping("/students/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable long id, HttpSession session) { studentService.delete(id); if (currentId(session)==id) session.invalidate(); return ResponseEntity.noContent().build(); }

    @PostMapping("/membership/selection")
    public Map<String,Object> selection(@RequestBody Map<String,List<Long>> body, HttpSession session) {
        List<Long> ids = body.getOrDefault("clubIds", List.of());
        session.setAttribute("selection", new ArrayList<>(new LinkedHashSet<>(ids)));
        return Map.of("clubIds", session.getAttribute("selection"));
    }
    @GetMapping("/membership/selection")
    public List<Map<String,Object>> review(HttpSession session) {
        List<Long> ids = selectionIds(session);
        return membershipService.toViews(clubService.findAll().stream().filter(c -> ids.contains(c.getClubId())).toList());
    }
    @PostMapping("/membership/confirm")
    public List<Map<String,Object>> confirm(HttpSession session) {
        List<Long> ids = selectionIds(session);
        List<Club> joined = membershipService.confirm(currentId(session), ids);
        session.removeAttribute("selection"); return membershipService.toViews(joined);
    }
    @GetMapping("/membership/my-clubs")
    public List<Map<String,Object>> myClubs(HttpSession session) { return membershipService.toViews(membershipService.clubsFor(studentService.get(currentId(session)))); }

    private long currentId(HttpSession session) {
        Object id = session.getAttribute("studentId");
        if (id == null) throw new IllegalStateException("Authentication required");
        return ((Number) id).longValue();
    }
    @SuppressWarnings("unchecked")
    private List<Long> selectionIds(HttpSession session) {
        Object value = session.getAttribute("selection");
        return value instanceof List<?> list ? list.stream().map(v -> ((Number) v).longValue()).toList() : List.of();
    }
    private Map<String,Object> studentView(Student s) {
        Map<String,Object> v = new LinkedHashMap<>();
        v.put("id", s.getStudentId()); v.put("name", s.getStudentName()); v.put("email", s.getEmail());
        v.put("course", s.getCourse()); v.put("year", s.getYearOfStudy()); v.put("clubs", s.getClubs().size());
        return v;
    }
}
