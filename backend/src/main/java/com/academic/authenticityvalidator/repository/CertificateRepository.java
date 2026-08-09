package com.academic.authenticityvalidator.repository;

import com.academic.authenticityvalidator.entity.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CertificateRepository extends JpaRepository<Certificate, Long> {

    Optional<Certificate> findByCertificateNumber(String certificateNumber);

    List<Certificate> findByStudentId(Long studentDbId);

    Optional<Certificate> findByVerificationHash(String verificationHash);

    boolean existsByCertificateNumber(String certificateNumber);
}
