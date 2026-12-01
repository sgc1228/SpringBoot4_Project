package com.inspirecamp7.myspringbootproject4.service;

import com.inspirecamp7.myspringbootproject4.controller.dto.StudentDTO;
import com.inspirecamp7.myspringbootproject4.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    //Student 등록
    @Transactional
    public StudentDTO.Response createStudent(StudentDTO.Request request){

    }
}
