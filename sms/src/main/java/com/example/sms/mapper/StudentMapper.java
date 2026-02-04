package com.example.sms.mapper;

import com.example.sms.dto.StudentDto;
import com.example.sms.entity.Student;

public class StudentMapper {
	
	public static Student mapsToStudent(StudentDto studentdto) {
		return new Student(studentdto.getId(),studentdto.getName(),studentdto.getEmail());
		
   }
	public static StudentDto mapsToStudentDto(Student student) {
		return new StudentDto (student.getId(),student.getName(),student.getEmail());
	}

}
