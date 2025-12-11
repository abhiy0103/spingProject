package com.example.training.controller;

import com.example.training.data.Course;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class MyRestController {

    @RequestMapping("/courses")
    public List<Course> getListCourses()
    {
        return Arrays.asList(
                new Course(1,"Python", "Abhi"),
                new Course  (2,"JAVA", "AbhiY")
        );
    }
}
