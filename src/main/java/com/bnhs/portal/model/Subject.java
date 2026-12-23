package com.bnhs.portal.model;
import jakarta.persistence.*;
@Entity @Table(name="subjects")
public class Subject { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(nullable=false,length=100) public String name; public Long gradeLevelId; public boolean active=true; }
