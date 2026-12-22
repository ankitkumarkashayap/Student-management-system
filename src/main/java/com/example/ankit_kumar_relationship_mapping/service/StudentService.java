package com.example.ankit_kumar_relationship_mapping.service;

import com.example.ankit_kumar_relationship_mapping.Repository.StudentRepository;
import com.example.ankit_kumar_relationship_mapping.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student registerStudent(Student student){

               return repository.save(student);
    }


    public boolean deleteStudentBy(int id){

          Optional<Student> student= repository.findById(id);

          if (student.isPresent()){
              repository.delete(student.get());
              return true;
          }

        return false;

    }

    public Optional<Student> findByid(int id){
          Optional<Student> student =   repository.findById(id);

          return  student;
    }
}
