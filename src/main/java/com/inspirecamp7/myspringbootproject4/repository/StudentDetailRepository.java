package com.inspirecamp7.myspringbootproject4.repository;

import com.inspirecamp7.myspringbootproject4.entity.StudentDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

//StudentDetailRepository 인터페이스
@Repository
public interface StudentDetailRepository extends JpaRepository<StudentDetail, Long> {
    
    Optional<StudentDetail> findByStudentId(Long studentId);

    //상세정보를 조회하면서 연관된 학생 정보까지 한 번에 가져옵니다.
    @Query("SELECT sd FROM StudentDetail sd JOIN FETCH sd.student WHERE sd.id = :id")
    Optional<StudentDetail> findByIdWithStudent(@Param("id") Long id);
    
    boolean existsByPhoneNumber(String phoneNumber);
    
    boolean existsByEmail(String email);
}