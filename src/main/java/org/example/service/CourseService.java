package org.example.service;

import java.util.List;

import org.example.repository.CourseRepository;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<String> loadTopics() {
        return courseRepository.findCourseTopics();
    }
}
