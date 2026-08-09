package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class CourseService {
//    Add new course
//
//    View all courses
//
//    Activate/Deactivate a course
    private final List<Course> courses = new ArrayList<>();

    public void addNewCourse(String courseName, String description, int durationInWeeks){
        long id = IdGenerator.getNextCourseId();
        Course newCourse = new Course(id,courseName, description, durationInWeeks, true);
        courses.add(newCourse);
    }

    public List<Course> viewAllCourse() {
        return courses;
    }

    public Course getCourse(long id){
        for(Course course: courses){
            if(course.getId() == id) {
                return course;
            }
        }

        throw new EntityNotFoundException("Course not found with id " + id);
    }

    public void updateCourseStatus(long id, boolean status){
        Course course = getCourse(id);
        course.setActive(status);
    }
}
