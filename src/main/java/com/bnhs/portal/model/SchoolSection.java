package com.bnhs.portal.model;
import jakarta.persistence.*;
@Entity @Table(name="school_sections", uniqueConstraints=@UniqueConstraint(columnNames={"school_year_id","grade_level_id","name"}))
public class SchoolSection { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(name="school_year_id",nullable=false) public Long schoolYearId; @Column(name="grade_level_id",nullable=false) public Long gradeLevelId; @Column(nullable=false,length=60) public String name; public int capacity=40; public String adviserUsername; public boolean active=true; }
