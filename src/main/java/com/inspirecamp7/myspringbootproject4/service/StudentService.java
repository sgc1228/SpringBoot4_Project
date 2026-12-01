package com.inspirecamp7.myspringbootproject4.service;

import com.inspirecamp7.myspringbootproject4.controller.dto.StudentDTO;
import com.inspirecamp7.myspringbootproject4.entity.Student;
import com.inspirecamp7.myspringbootproject4.exception.BusinessException;
import com.inspirecamp7.myspringbootproject4.exception.ErrorCode;
import com.inspirecamp7.myspringbootproject4.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    //Student 등록
    @Transactional
    public StudentDTO.Response createStudent(StudentDTO.Request request){
        //학번이 중복되면 Exception 발생
        if(studentRepository.existsByStudentNumber(request.getStudentNumber())){
            //throw new BusinessException("이미 존재하는 학번입니다.", HttpStatus.CONFLICT);
            throw new BusinessException(ErrorCode.STUDENT_NUMBER_DUPLICATE,request.getStudentNumber());
        }
        //Request DTO => Entity로 변환
        Student student = Student.builder()
                .name(request.getName())
                .studentNumber(request.getStudentNumber())
                .build();
        Student savedStudent = studentRepository.save(student);
        //Entity => Response DTO 변환
        return StudentDTO.Response.fromEntity(savedStudent);
    }
    //Id로 1명의 학생조회
    public StudentDTO.Response getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Student", "id", id));
        return StudentDTO.Response.fromEntity(student);
    }
    //StudentNumber(학번)으로 1명의 학생조회
    public StudentDTO.Response getStudentByStudentNumber(String studentNumber) {
        Student student = studentRepository.findByStudentNumber(studentNumber)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Student", "Student Number", studentNumber));
        return StudentDTO.Response.fromEntity(student);
    }
    //Student 목록 조회
    public List<StudentDTO.Response> getAllStudentsVer1() {
        //List<Student> => Stream<Student> => Stream<StudentDTO.Response> => List<StudentDTO.Response>
        List<Student> studentList = studentRepository.findAll();
        Stream<Student> studentStream = studentList.stream();
        //Stream map(Function) Function의 R apply(T t)  T -> R
        Stream<StudentDTO.Response> dtoResponseStream =
                studentStream.map(entity -> StudentDTO.Response.fromEntity(entity));
        List<StudentDTO.Response> dtoResponseList = dtoResponseStream.toList();
        return dtoResponseList;
    }

    public List<StudentDTO.Response> getAllStudents() {
                //1단계: List<Student>
        return studentRepository.findAll()
                //2단계: Stream<Student>
                .stream()
                //3단계: Stream<StudentDTO.Response>
                //.map(studentEntity -> StudentDTO.Response.fromEntity(studentEntity))
                .map(StudentDTO.Response::fromEntity)
                //4단계: List<StudentDTO.Response>
                .toList();
    }

    //Student 수정
    @Transactional
    public StudentDTO.Response updateStudent(Long id, StudentDTO.Request request) {
        // Find the student
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Student", "id", id));

        // 저장된 학번(student.getStudentNumber())과 요청한 학번(request.getStudentNumber())이 일치하지 않으면
        if (!student.getStudentNumber().equals(request.getStudentNumber()) &&
                //요청한 학번이 중복되는지 체크하기 위해서 해당학번으로 Student 조회
                studentRepository.existsByStudentNumber(request.getStudentNumber())) {
            throw new BusinessException(ErrorCode.STUDENT_NUMBER_DUPLICATE,
                    request.getStudentNumber());
        }

        // Setter Method를 호출하면 Dirty Checking을 해서 Update SQL이 실행됨
        student.setName(request.getName());
        student.setStudentNumber(request.getStudentNumber());

        return StudentDTO.Response.fromEntity(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Student", "id", id);
        }
        studentRepository.deleteById(id);
    }

}
