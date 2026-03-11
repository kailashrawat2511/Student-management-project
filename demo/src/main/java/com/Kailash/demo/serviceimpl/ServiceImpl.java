package com.Kailash.demo.serviceimpl;

import com.Kailash.demo.entity.Student;
import com.Kailash.demo.repository.StudentRepository;
import com.Kailash.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceImpl implements StudentService {

    @Autowired
     StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents()
    {
        return studentRepository.findAll();
    }
    @Override
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    @Override
    public Student getById(int id) {
        return studentRepository.findById(id).get();
    }

    @Override
    public void deleteById(int id) {
        studentRepository.deleteById(id);
    }

}
