package com.bnhs.portal.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="audit_logs")
public class AuditLog { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String actor; @Column(nullable=false,length=100) public String action; @Column(length=100) public String entityType; public Long entityId; @Column(columnDefinition="TEXT") public String details; public LocalDateTime createdAt=LocalDateTime.now(); }
