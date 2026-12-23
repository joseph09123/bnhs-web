package com.bnhs.portal.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="admission_applications")
public class AdmissionApplication {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false,unique=true,length=32) public String referenceNumber;
 @Column(nullable=false,length=100) public String applicantName;
 @Column(nullable=false,length=120) public String email;
 @Column(length=30) public String contactNumber;
 @Column(length=100) public String guardianName;
 @Column(length=30) public String guardianContact;
 @Column(nullable=false,length=20) public String gradeApplying;
 @Column(length=160) public String previousSchool;
 @Column(length=500) public String documentPath;
 @Column(length=40) public String documentOriginalName;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=32) public Status status=Status.SUBMITTED;
 @Column(columnDefinition="TEXT") public String internalNotes;
 @Column(length=500) public String applicantMessage;
 public String reviewedBy;
 public LocalDateTime submittedAt=LocalDateTime.now();
 public LocalDateTime updatedAt=LocalDateTime.now();
 public Long convertedStudentId;
 public enum Status { SUBMITTED, UNDER_REVIEW, INCOMPLETE, QUALIFIED, WAITLISTED, ACCEPTED, NOT_APPROVED, ENROLLED, WITHDRAWN }
}
