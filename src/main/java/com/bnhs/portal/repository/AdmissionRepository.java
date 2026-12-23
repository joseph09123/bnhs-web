package com.bnhs.portal.repository;
import com.bnhs.portal.model.AdmissionApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface AdmissionRepository extends JpaRepository<AdmissionApplication, Long> {
    Optional<AdmissionApplication> findByReferenceNumber(String referenceNumber);
    long countByStatusNot(com.bnhs.portal.model.AdmissionApplication.Status status);
    List<AdmissionApplication> findAllByOrderBySubmittedAtDesc();
}
