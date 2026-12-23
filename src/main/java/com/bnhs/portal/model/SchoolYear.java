package com.bnhs.portal.model;
import jakarta.persistence.*;
@Entity @Table(name="school_years")
public class SchoolYear { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(nullable=false,unique=true,length=20) public String name; public boolean active; public SchoolYear(){} public SchoolYear(String n,boolean a){name=n;active=a;} }
