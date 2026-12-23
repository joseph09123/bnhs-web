package com.bnhs.portal.model;
import jakarta.persistence.*;
@Entity @Table(name="school_profile")
public class SchoolProfile { @Id public Long id=1L; @Column(length=180) public String officialName="Bulusan National High School"; @Column(length=240) public String address="Bulusan, Sorsogon"; @Column(columnDefinition="TEXT") public String history; @Column(columnDefinition="TEXT") public String vision; @Column(columnDefinition="TEXT") public String mission; @Column(columnDefinition="TEXT") public String coreValues; @Column(length=160) public String contactEmail; @Column(length=40) public String contactNumber; @Column(length=500) public String facebookUrl="https://web.facebook.com/OfficialBNHSpage"; @Column(length=500) public String introductionVideoUrl; }
