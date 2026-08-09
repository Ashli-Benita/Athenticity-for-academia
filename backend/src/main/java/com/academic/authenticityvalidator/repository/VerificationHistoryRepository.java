package com.academic.authenticityvalidator.repository;

import com.academic.authenticityvalidator.entity.VerificationHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VerificationHistoryRepository extends JpaRepository<VerificationHistory, Long> {

    List<VerificationHistory> findAllByOrderByVerifiedAtDesc();

    List<VerificationHistory> findByCertificateId(Long certificateId);
}
