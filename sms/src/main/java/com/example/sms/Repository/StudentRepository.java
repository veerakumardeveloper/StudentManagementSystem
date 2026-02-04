package com.example.sms.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.sms.dto.StudentDto;
import com.example.sms.entity.Student;
  // repository are nothing but data access layer  by using this we can easily done CRUD operations
public interface StudentRepository extends JpaRepository<Student, Long> {
 
	List<Student> findByname(String name);
}
