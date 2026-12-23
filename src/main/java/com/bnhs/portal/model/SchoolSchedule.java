package com.bnhs.portal.model;
import jakarta.persistence.*;import java.time.LocalDateTime;
@Entity @Table(name="school_schedules")
public class SchoolSchedule { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;@Column(nullable=false,length=160) public String title;@Column(columnDefinition="TEXT") public String description;@Column(length=140) public String location;public Long schoolYearId;public Long sectionId;@Enumerated(EnumType.STRING) @Column(nullable=false,length=20) public Audience audience=Audience.ALL_PORTALS;public LocalDateTime startsAt;public LocalDateTime endsAt;public boolean published=true;public String createdBy;public enum Audience{PUBLIC,STUDENTS,TEACHERS,ALL_PORTALS} }
