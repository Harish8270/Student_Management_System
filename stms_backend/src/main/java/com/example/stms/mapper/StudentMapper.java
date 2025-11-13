package com.example.stms.mapper;

import com.example.stms.dto.StudentDto;
import com.example.stms.entity.Student;

public class StudentMapper {

	public static StudentDto mapToEmployeeDto(Student student) {
		return new StudentDto(student.getId(),student.getFirstName(),student.getLastName(),student.getDepartmentName(),student.getDateOfBirth(),student.getAge(),student.getEmail(), student.getAddress(),student.getDistrict(),student.getStateName(),student.getMobileNumber(),student.getImageData());
	}
	
	public static Student mapToEmployee(StudentDto studentDto) {
		return new Student(studentDto.getId(),studentDto.getFirstName(),studentDto.getLastName(),studentDto.getDepartmentName(),studentDto.getDateOfBirth(),studentDto.getAge(),studentDto.getEmail(), studentDto.getAddress(),studentDto.getDistrict(),studentDto.getStateName(),studentDto.getMobileNumber(),studentDto.getImageData());
	}
}
