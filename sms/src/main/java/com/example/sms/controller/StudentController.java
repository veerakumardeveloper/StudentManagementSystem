package com.example.sms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sms.Services.StudentServices;
import com.example.sms.dto.StudentDto;

import lombok.AllArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@AllArgsConstructor
@RequestMapping("/api/students")
public class StudentController {
	 
	StudentServices service;
	@PostMapping
	public ResponseEntity<StudentDto> register(@RequestBody StudentDto studentdto){
		StudentDto student =service.register(studentdto);
		return new ResponseEntity<StudentDto>(student, HttpStatus.CREATED);
	}
	@GetMapping
	public ResponseEntity<List<StudentDto>> getAll(){
		List<StudentDto> student=service.getAll();
		return ResponseEntity.ok(student);
	}
	@GetMapping("/{id}")
	public ResponseEntity<StudentDto> findById(@PathVariable("id") Long id){
		StudentDto student = service.getById(id);
		return ResponseEntity.ok(student);
	}
	@GetMapping("/search/{name}")
	public ResponseEntity<List<StudentDto>>findByName(@PathVariable("name") String name){
		List<StudentDto> student = service.searchByname(name);
		return ResponseEntity.ok(student);
		
	}
	@PutMapping("/{id}")
	public ResponseEntity<StudentDto> updateById(@PathVariable("id") Long id , @RequestBody StudentDto studentdto){
		StudentDto student =  service.updateById(id, studentdto);
		return ResponseEntity.ok(student);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteById(@PathVariable("id") Long id){
		 service.deleteById(id);
		return ResponseEntity.ok("Student deleted successfully...");
		
	}
	

}
