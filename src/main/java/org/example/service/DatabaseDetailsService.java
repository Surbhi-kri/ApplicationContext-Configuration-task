package org.example.service;

import org.example.properties.DatabaseProperties;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DatabaseDetailsService {

    private final DatabaseProperties databaseProperties;
    private final String courseTitle;

    public DatabaseDetailsService(DatabaseProperties databaseProperties,
                                  @Value("${course.title}") String courseTitle) {
        this.databaseProperties = databaseProperties;
        this.courseTitle = courseTitle;
    }

    public String describe() {
        return "course=" + courseTitle
                + ", vendor=" + databaseProperties.getVendor()
                + ", driver=" + databaseProperties.getDriverClassName()
                + ", url=" + databaseProperties.getUrl()
                + ", username=" + databaseProperties.getUsername();
    }
}
