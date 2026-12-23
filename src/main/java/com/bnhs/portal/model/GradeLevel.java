package com.bnhs.portal.model;
import jakarta.persistence.*;
@Entity @Table(name="grade_levels")
public class GradeLevel { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(nullable=false,unique=true,length=30) public String name; public int sortOrder; public boolean active=true; public GradeLevel(){} public GradeLevel(String n,int s){name=n;sortOrder=s;} }
