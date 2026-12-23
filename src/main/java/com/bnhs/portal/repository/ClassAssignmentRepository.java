package com.bnhs.portal.repository;
import com.bnhs.portal.model.ClassAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ClassAssignmentRepository extends JpaRepository<ClassAssignment, Long> {
    List<ClassAssignment> findByTeacherIdAndActiveTrue(Long teacherId);
    List<ClassAssignment> findBySectionIdAndActiveTrue(Long sectionId);
}
