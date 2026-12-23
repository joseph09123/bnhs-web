package com.bnhs.portal.model;
import jakarta.persistence.*;import java.time.LocalDateTime;
@Entity @Table(name="portal_notifications")
public class PortalNotification { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;@Column(nullable=false) public Long userId;@Column(nullable=false,length=160) public String title;@Column(nullable=false,columnDefinition="TEXT") public String message;@Column(name="is_read",nullable=false) public boolean read=false;public LocalDateTime createdAt=LocalDateTime.now(); }
