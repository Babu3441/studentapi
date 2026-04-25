package com.example.studentapi.repository;
import 
org.springframework.data.jpa.repository.JpaRepository;
import 
com.example.studentapi.model.Student;

import java.util.List;

public interface  StudentRepository extends JpaRepository <Student,Integer>{
List<Student> findByName(String name);
    
}
