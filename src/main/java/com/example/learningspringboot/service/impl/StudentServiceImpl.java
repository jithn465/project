package com.example.learningspringboot.service.impl;

import com.example.learningspringboot.dto.StudentDto;
import com.example.learningspringboot.entity.Student;
import com.example.learningspringboot.repository.StudentRepository;
import com.example.learningspringboot.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository = null;


    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students= studentRepository.findAll();
        List<StudentDto> studentDtoList=students.stream().map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail())).toList();
        return studentDtoList;
    }
}
