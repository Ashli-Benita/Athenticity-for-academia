package com.academic.authenticityvalidator.repository;

import com.academic.authenticityvalidator.entity.University;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UniversityRepository extends JpaRepository<University, Long> {

    Optional<University> findByCode(String code);

    Optional<University> findByUniversityNameIgnoreCase(String universityName);
}
