package com.campusclub.portal.service;

import com.campusclub.portal.dto.ClubRequest;
import com.campusclub.portal.entity.Club;
import com.campusclub.portal.repository.ClubRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ClubService {
    private final ClubRepository clubs;
    public ClubService(ClubRepository clubs) { this.clubs = clubs; }
    @Transactional(readOnly = true)
    public List<Club> findAll() { List<Club> result = clubs.findAll(); result.forEach(c -> c.getStudents().size()); return result; }
    @Transactional(readOnly = true)
    public Club get(long id) {
        Club club = clubs.findById(id).orElseThrow(() -> new IllegalArgumentException("Club not found"));
        club.getStudents().size();
        return club;
    }
    @Transactional
    public Club save(ClubRequest request) { return clubs.save(new Club(request.clubName().trim(), request.category().trim(),
        request.facultyCoordinator().trim(), request.maximumMembers(), request.description().trim())); }
    @Transactional
    public Club update(long id, ClubRequest request) {
        Club club = get(id);
        if (request.maximumMembers() < club.getStudents().size()) throw new IllegalArgumentException("Capacity cannot be below current membership");
        club.setClubName(request.clubName().trim()); club.setCategory(request.category().trim());
        club.setFacultyCoordinator(request.facultyCoordinator().trim()); club.setMaximumMembers(request.maximumMembers());
        club.setDescription(request.description().trim()); return club;
    }
    @Transactional
    public void delete(long id) {
        Club club = get(id);
        if (!club.getStudents().isEmpty()) throw new IllegalArgumentException("Club cannot be deleted while it has members");
        clubs.delete(club);
    }
}
