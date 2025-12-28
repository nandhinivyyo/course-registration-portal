package com.example.Course.Registration.System.service;

import com.example.Course.Registration.System.model.CourseRegistry;
import com.example.Course.Registration.System.repository.CourseRegRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseRegService {

    @Autowired
    private CourseRegRepo courseRegRepo;

    public List<CourseRegistry> coursesRegistered() {
        return courseRegRepo.findAll();
    }

    public void registerCourse(String name, String emailId, String courseName) {
        CourseRegistry courseRegistry = new CourseRegistry(name, emailId, courseName);
        courseRegRepo.save(courseRegistry);
    }
}
