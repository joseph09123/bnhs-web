package com.bnhs.portal.repository;
import com.bnhs.portal.model.SchoolYear;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface SchoolYearRepository extends JpaRepository<SchoolYear, Long> {
    Optional<SchoolYear> findFirstByActiveTrue();
}
