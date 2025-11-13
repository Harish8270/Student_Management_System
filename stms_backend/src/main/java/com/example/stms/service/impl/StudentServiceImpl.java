package com.example.stms.service.impl;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.stms.dto.StudentDto;
import com.example.stms.entity.Student;
import com.example.stms.exception.ResourceNotFoundException;
import com.example.stms.mapper.StudentMapper;
import com.example.stms.repository.StudentRepository;
import com.example.stms.service.StudentService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class StudentServiceImpl implements StudentService {
	
	private StudentRepository studentRepo;
	
	public StudentServiceImpl(StudentRepository studentRepo) {
		super();
		this.studentRepo = studentRepo;
	}

	@Override
	public StudentDto createStudent(StudentDto studentDto) {
		Student student = StudentMapper.mapToEmployee(studentDto);
		Student savedStudent = studentRepo.save(student);
		return StudentMapper.mapToEmployeeDto(savedStudent);
	}

	@Override
	public StudentDto getStudentById(Long studentId) {
		Student student = studentRepo.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student is not exists with given id : "+studentId));
		
		return StudentMapper.mapToEmployeeDto(student);
	}

	@Override
	public List<StudentDto> getAllStudents() {
		List<Student> students  = studentRepo.findAll();
		return students.stream().map((student)-> StudentMapper.mapToEmployeeDto(student)).collect(Collectors.toList());
	}

	@Override
	public StudentDto updateStudent(Long studentId, StudentDto updatedStudent) {
		Student student = studentRepo.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student is not exists with given id : "+studentId));
		
		student.setFirstName(updatedStudent.getFirstName());
		student.setLastName(updatedStudent.getLastName());
		student.setEmail(updatedStudent.getEmail());
		
		Student updatedStudentObj = studentRepo.save(student);
		
		return StudentMapper.mapToEmployeeDto(updatedStudentObj);
	}

	@Override
	public void deleteStudent(Long studentId) {
		Student student =studentRepo.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student is not exists with given id : "+studentId));
		studentRepo.delete(student);
	}
}
