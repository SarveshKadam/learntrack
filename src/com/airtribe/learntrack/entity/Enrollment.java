package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.enums.Status;

import java.time.LocalDate;

public class Enrollment {
    private long id;
    private long studentId;
    private long courseId;
    private LocalDate enrollmentDate;
    private Status status;

    public Enrollment(long id, long studentId, long courseId, LocalDate enrollmentDate, Status status) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public long getStudentId() {
        return studentId;
    }

    public void setStudentId(long studentId) {
        this.studentId = studentId;
    }

    public long getCourseId() {
        return courseId;
    }

    public void setCourseId(long courseId) {
        this.courseId = courseId;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
