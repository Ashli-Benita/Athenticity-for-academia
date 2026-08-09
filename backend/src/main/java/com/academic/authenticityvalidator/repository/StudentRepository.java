package com.academic.authenticityvalidator.repository;

import com.academic.authenticityvalidator.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByRegisterNumber(String registerNumber);

    Optional<Student> findByStudentNameIgnoreCaseAndRegisterNumber(String studentName, String registerNumber);

    boolean existsByRegisterNumber(String registerNumber);

    boolean existsByEmail(String email);
}
