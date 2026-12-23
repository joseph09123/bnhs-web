package com.bnhs.portal.repository;
import com.bnhs.portal.model.SchoolSection;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface SchoolSectionRepository extends JpaRepository<SchoolSection, Long> {
    List<SchoolSection> findBySchoolYearIdAndActiveTrueOrderByGradeLevelIdAscNameAsc(Long schoolYearId);
    List<SchoolSection> findByGradeLevelIdAndSchoolYearIdAndActiveTrue(Long gradeLevelId, Long schoolYearId);
}
