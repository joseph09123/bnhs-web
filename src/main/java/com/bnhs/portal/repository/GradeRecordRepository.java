package com.bnhs.portal.repository;
import com.bnhs.portal.model.GradeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface GradeRecordRepository extends JpaRepository<GradeRecord, Long> {
    List<GradeRecord> findByStudentIdOrderBySchoolYearIdDesc(Long studentId);
    List<GradeRecord> findByEncodedBy(Long teacherId);
    Optional<GradeRecord> findByStudentIdAndSubjectIdAndSchoolYearIdAndGradingPeriod(Long studentId, Long subjectId, Long schoolYearId, String gradingPeriod);
    List<GradeRecord> findByStatus(GradeRecord.Status status);
}
