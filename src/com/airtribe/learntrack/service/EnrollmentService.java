package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.Status;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {
//    Enroll a student in a course
//
//    View enrollments for a student
//
//    Mark enrollment as completed/cancelled
    private final List<Enrollment> enrollmentList = new ArrayList<>();

    public void addEnrollment(long studentId, long courseId, LocalDate enrollmentDate){
        long id = IdGenerator.getNextEnrollmentId();
        Enrollment newEnrollment = new Enrollment(id, studentId, courseId, enrollmentDate, Status.ACTIVE);
        enrollmentList.add(newEnrollment);
    }

    public List<Enrollment> getEnrollmentforStudent(long studentId){
        List<Enrollment> enrollments = new ArrayList<>();
        for(Enrollment enrollment: enrollmentList){
            if(enrollment.getStudentId() == studentId) {
                enrollments.add(enrollment);
            }
        }
        return  enrollments;
    }

    public Enrollment getEnrollment(long id) {
        for(Enrollment enrollment: enrollmentList){
            if(enrollment.getId() == id) {
                return  enrollment;
            }
        }
        throw new EntityNotFoundException("Enrollment not found with ID " + id);
    }

    public void updateEnrollmentStatus(long id, Status status){
        Enrollment enrollment = getEnrollment(id);

        enrollment.setStatus(status);
    }
}
