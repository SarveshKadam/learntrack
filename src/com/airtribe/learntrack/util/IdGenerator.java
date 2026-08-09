package com.airtribe.learntrack.util;

public class IdGenerator {
     private static long studentIdCounter = 1;
     private static long courseIdCounter = 1;
     private static long enrollmentIdCounter = 1;

    public static long getNextStudentId(){
        return studentIdCounter++;
    }

    public static long getNextCourseId(){
        return courseIdCounter++;
    }

    public static long getNextEnrollmentId(){
        return enrollmentIdCounter++;
    }

}
