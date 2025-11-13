package com.example.stms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stms.dto.StudentDto;
import com.example.stms.service.StudentService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private StudentService service;
	
	public StudentController(StudentService service) {
		super();
		this.service = service;
	}



	@PostMapping("/create")
	public ResponseEntity<StudentDto> createStudent(@RequestBody StudentDto studentDto){
		StudentDto savedStudentDto  = service.createStudent(studentDto);
		
		return new ResponseEntity<>(savedStudentDto, HttpStatus.CREATED);	
	}
	
	
	@GetMapping("/get/{id}")
	public ResponseEntity<StudentDto> getStudentById(@PathVariable("id") Long studentId){
		StudentDto studentDto = service.getStudentById(studentId);
		return ResponseEntity.ok(studentDto);	
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<StudentDto>> getAllEmployees(){
		List<StudentDto>  students =service.getAllStudents();
		return ResponseEntity.ok(students);
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<StudentDto> updateStudent(@PathVariable("id") Long studentId,@RequestBody StudentDto updateStudent){
		StudentDto studentDto = service.updateStudent(studentId, updateStudent);
		return ResponseEntity.ok(studentDto);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable("id") Long studentId){
		service.deleteStudent(studentId);
		return ResponseEntity.ok("Student deleted successfully!...");
	}
	
}
