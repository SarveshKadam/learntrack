package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private final List<Student> students = new ArrayList<>();
    public void addStudent(String firstName, String lastName, String email, String batch){
        long id = IdGenerator.getNextStudentId();
        Student newStudent = new Student(id, firstName, lastName, email, batch);
        students.add(newStudent);
    }

    public void addStudent(String firstName, String lastName, String batch){
        addStudent(firstName, lastName, "NA", batch);
    }

    public List<Student> getAllStudents(){
        return students;
    }

    public Student findStudent(long id) {
        for(Student student: students){
            if(student.getId() == id){
                return student;
            }
        }

        throw new EntityNotFoundException("Student not found with ID " + id);
    }

    public void removeStudent(long id){
        Student student = findStudent(id);
        student.setActive(false);
    }
}
