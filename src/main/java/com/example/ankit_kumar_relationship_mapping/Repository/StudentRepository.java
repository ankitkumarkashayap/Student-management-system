package com.example.ankit_kumar_relationship_mapping.Repository;

import com.example.ankit_kumar_relationship_mapping.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

}
