package com.bnhs.portal.model;

import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity @Table(name="portal_users", uniqueConstraints=@UniqueConstraint(columnNames="username"))
public class PortalUser implements UserDetails {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
    @Column(nullable=false, unique=true, length=60) public String username;
    @Column(nullable=false) public String password;
    @Column(nullable=false, length=100) public String fullName;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=24) public PortalRole role;
    @Column(nullable=false) public boolean enabled=true;
    public boolean mustChangePassword=false;
    @Column(length=120) public String email;
    @Column(length=30) public String contactNumber;
    @Column(unique=true, length=40) public String studentNumber;
    public LocalDateTime createdAt=LocalDateTime.now();
    public PortalUser() {}
    @Override public Collection<? extends GrantedAuthority> getAuthorities(){ return List.of(new SimpleGrantedAuthority("ROLE_"+role.name())); }
    @Override public String getPassword(){return password;}
    @Override public String getUsername(){return username;}
    @Override public boolean isAccountNonExpired(){return true;}
    @Override public boolean isAccountNonLocked(){return enabled;}
    @Override public boolean isCredentialsNonExpired(){return true;}
    @Override public boolean isEnabled(){return enabled;}
    public Long getId(){return id;} public String getFullName(){return fullName;} public PortalRole getRole(){return role;}
}
