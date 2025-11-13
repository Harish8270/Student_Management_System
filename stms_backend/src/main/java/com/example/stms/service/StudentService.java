package com.example.stms.service;

import java.util.List;

import com.example.stms.dto.StudentDto;

public interface StudentService {
	StudentDto createStudent(StudentDto studentDto);
	
	StudentDto getStudentById(Long studentId);
	
	List<StudentDto> getAllStudents();
	
	StudentDto updateStudent(Long studentId, StudentDto updatedStudent);
	
	void deleteStudent(Long studentId);
}
