package com.example.learningspringboot.service;

import com.example.learningspringboot.dto.StudentDto;

import java.util.List;

public interface StudentService {

    List<StudentDto> getAllStudents();
}
