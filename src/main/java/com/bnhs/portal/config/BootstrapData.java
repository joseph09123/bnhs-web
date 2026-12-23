package com.bnhs.portal.config;
import com.bnhs.portal.model.*; import com.bnhs.portal.repository.*; import org.springframework.beans.factory.annotation.Value; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration; import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration public class BootstrapData {
 @Bean CommandLineRunner initialize(PortalUserRepository users,GradeLevelRepository grades,PasswordEncoder encoder,@Value("${BNHS_ADMIN_USERNAME:}") String adminName,@Value("${BNHS_ADMIN_PASSWORD:}") String adminPassword){return args->{
  String[] levels={"Grade 7","Grade 8","Grade 9","Grade 10","Grade 11","Grade 12"}; for(int i=0;i<levels.length;i++){final String n=levels[i];if(!grades.existsByName(n)){GradeLevel g=new GradeLevel(n,i+7);grades.save(g);}}
  if(!adminName.isBlank()&&!adminPassword.isBlank()&&adminPassword.length()>=12&&!users.findByUsername(adminName).isPresent()){PortalUser u=new PortalUser();u.username=adminName;u.password=encoder.encode(adminPassword);u.fullName="System Administrator";u.role=PortalRole.ADMIN;users.save(u);}
 };}
}
