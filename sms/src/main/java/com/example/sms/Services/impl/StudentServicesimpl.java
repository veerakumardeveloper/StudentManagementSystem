package com.example.sms.Services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.sms.Exceptions.IdNotFoundException;
import com.example.sms.Repository.StudentRepository;
import com.example.sms.Services.StudentServices;
import com.example.sms.dto.StudentDto;
import com.example.sms.entity.Student;
import com.example.sms.mapper.StudentMapper;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Service
@AllArgsConstructor

public class StudentServicesimpl implements StudentServices{
	
	private final StudentRepository repo;

	@Override
	public StudentDto register(StudentDto studentdto) {
		 Student student   =StudentMapper.mapsToStudent(studentdto);
		       Student stu = repo.save(student);
		return StudentMapper.mapsToStudentDto(stu);
	}

	@Override
	public List<StudentDto> getAll() {
		List<Student> student=repo.findAll();
		return student.stream().map((students)-> StudentMapper.mapsToStudentDto(students)).collect(Collectors.toList());
	}

	@Override
	public StudentDto getById(Long id) {
		Student student =repo.findById(id).orElseThrow(()->new IdNotFoundException("ID not found"+id));
		return StudentMapper.mapsToStudentDto(student);
	}

	@Override
	public StudentDto updateById(Long id, StudentDto studentdto) {
		 Student student = repo.findById(id).orElseThrow(()-> new IdNotFoundException("Id not found" +id));
		      student.setId(studentdto.getId());
		      student.setName(studentdto.getName());
		      student.setEmail(studentdto.getEmail());
		      Student update =  repo.save(student);
		return StudentMapper.mapsToStudentDto(update) ;
	}

	@Override
	public String deleteById(Long id) {
		repo.findById(id).orElseThrow(()-> new IdNotFoundException("Id not found" + id));
		    repo.deleteById(id);
		return id+" deleted successfully";
	}

	@Override
	public List<StudentDto> searchByname(String name) {
		List<Student> student = repo.findByname(name);
		if(student.size()== 0) {
			throw new IdNotFoundException("id not found");
		}
		return student.stream().map((students)-> StudentMapper.mapsToStudentDto(students)).collect(Collectors.toList());
	}

}
