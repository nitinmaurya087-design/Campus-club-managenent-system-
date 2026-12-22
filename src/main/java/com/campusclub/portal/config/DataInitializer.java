package com.campusclub.portal.config;

import com.campusclub.portal.entity.*;
import com.campusclub.portal.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedData(StudentRepository students, ClubRepository clubs, PasswordEncoder encoder) {
        return args -> {
            if (students.count() == 0) {
                students.save(new Student("Alex Morgan", "alex.morgan@campus.edu", encoder.encode("campus123"), "Computer Science", "Year 2"));
            }
            if (clubs.count() == 0) {
                clubs.save(new Club("Tech Innovators", "Technology", "Dr. Priya Shah", 60, "Build, experiment and shape the future with curious minds."));
                clubs.save(new Club("Lens & Light", "Creative", "Maya Collins", 40, "See campus differently through photography and visual stories."));
                clubs.save(new Club("Campus Runners", "Sports", "Jordan Lee", 80, "A welcoming running community for every pace and goal."));
                clubs.save(new Club("Green Campus", "Social impact", "Dr. Elena Morris", 50, "Turn small actions into a more sustainable campus."));
            }
        };
    }
}
