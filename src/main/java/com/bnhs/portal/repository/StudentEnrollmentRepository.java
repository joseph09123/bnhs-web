package com.bnhs.portal.repository;
import com.bnhs.portal.model.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment, Long> {
    Optional<StudentEnrollment> findByStudentIdAndSchoolYearId(Long studentId, Long schoolYearId);
    List<StudentEnrollment> findBySectionIdAndSchoolYearIdAndStatus(Long sectionId, Long schoolYearId, StudentEnrollment.Status status);
    List<StudentEnrollment> findByStudentIdOrderByAssignedAtDesc(Long studentId);
}
