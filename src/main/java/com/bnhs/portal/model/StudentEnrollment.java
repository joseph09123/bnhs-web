package com.bnhs.portal.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="student_enrollments", uniqueConstraints=@UniqueConstraint(columnNames={"student_id","school_year_id"}))
public class StudentEnrollment { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(name="student_id",nullable=false) public Long studentId; @Column(name="school_year_id",nullable=false) public Long schoolYearId; @Column(nullable=false) public Long gradeLevelId; @Column(nullable=false) public Long sectionId; @Enumerated(EnumType.STRING) public Status status=Status.ACTIVE; public LocalDateTime assignedAt=LocalDateTime.now(); public String assignedBy; public String remarks; public enum Status { ACTIVE, PROMOTED, RETAINED, TRANSFERRED, WITHDRAWN } }
