package com.bnhs.portal.model;
import jakarta.persistence.*;
@Entity @Table(name="class_assignments")
public class ClassAssignment { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long schoolYearId; public Long sectionId; public Long subjectId; public Long teacherId; public boolean active=true; }
