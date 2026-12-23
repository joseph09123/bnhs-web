package com.bnhs.portal.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="learning_materials")
public class LearningMaterial { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(nullable=false,length=180) public String title; @Column(columnDefinition="TEXT") public String description; public Long sectionId; public Long subjectId; public Long uploadedBy; @Column(nullable=false,length=500) public String filePath; public String originalName; public boolean published=true; public LocalDateTime uploadedAt=LocalDateTime.now(); }
