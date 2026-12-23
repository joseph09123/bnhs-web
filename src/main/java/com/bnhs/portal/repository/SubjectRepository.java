package com.bnhs.portal.repository;
import com.bnhs.portal.model.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
