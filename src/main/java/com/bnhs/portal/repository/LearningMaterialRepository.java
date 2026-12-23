package com.bnhs.portal.repository;
import com.bnhs.portal.model.LearningMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface LearningMaterialRepository extends JpaRepository<LearningMaterial, Long> {
    List<LearningMaterial> findByPublishedTrueOrderByUploadedAtDesc();
    List<LearningMaterial> findBySectionIdAndPublishedTrueOrderByUploadedAtDesc(Long sectionId);
}
