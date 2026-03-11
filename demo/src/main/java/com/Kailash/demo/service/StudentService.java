package com.Kailash.demo.service;

import com.Kailash.demo.entity.Student;

import java.util.List;

public interface StudentService {

    public List<Student> getAllStudents();

    void saveStudent(Student student);

    public Student getById(int id);

    public void deleteById(int id);

}
