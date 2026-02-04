package com.example.sms.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.sms.dto.StudentDto;
@Service
public interface StudentServices {
	
	StudentDto register (StudentDto studentdto);
	
	List<StudentDto> getAll();
	
	StudentDto getById(Long id);
	
	StudentDto updateById(Long id, StudentDto studentdto);
	
	String deleteById(Long id);
	
	List<StudentDto> searchByname(String name);
	
	

}
