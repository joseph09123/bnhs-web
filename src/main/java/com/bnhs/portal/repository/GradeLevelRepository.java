package com.bnhs.portal.repository;
import com.bnhs.portal.model.GradeLevel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface GradeLevelRepository extends JpaRepository<GradeLevel, Long> {
    boolean existsByName(String name);
    List<GradeLevel> findAllByOrderBySortOrderAsc();
}
