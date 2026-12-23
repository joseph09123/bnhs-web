package com.bnhs.portal.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="content_posts")
public class ContentPost {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false,length=180) public String title;
 @Column(nullable=false,columnDefinition="TEXT") public String body;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=30) public Category category=Category.NEWS;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) public PostStatus status=PostStatus.DRAFT;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) public Audience audience=Audience.PUBLIC;
 @Column(length=500) public String mediaPath;
 @Column(length=20) public String mediaType;
 public LocalDateTime eventDate;
 public boolean featured=false;
 public String author;
 public Long targetSectionId;
 public LocalDateTime createdAt=LocalDateTime.now();
 public LocalDateTime publishedAt;
 public enum Category { ANNOUNCEMENT, ACHIEVEMENT, EVENT, NEWS, ACTIVITIES, ADMISSIONS, OTHER }
 public enum PostStatus { DRAFT, PUBLISHED, ARCHIVED }
 public enum Audience { PUBLIC, STUDENTS, TEACHERS, ALL_PORTALS }
}
