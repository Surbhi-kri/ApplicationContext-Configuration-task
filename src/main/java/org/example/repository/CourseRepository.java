package org.example.repository;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class CourseRepository {

    public List<String> findCourseTopics() {
        return List.of("Component scanning", "Bean scopes", "Profiles", "Configuration properties");
    }
}
