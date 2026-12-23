package com.bnhs.portal.config;
import com.bnhs.portal.service.PortalUserDetailsService; import org.springframework.context.annotation.*; import org.springframework.security.authentication.dao.DaoAuthenticationProvider; import org.springframework.security.config.annotation.web.builders.HttpSecurity; import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.security.web.SecurityFilterChain;
@Configuration public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean DaoAuthenticationProvider authenticationProvider(PortalUserDetailsService users,PasswordEncoder encoder){DaoAuthenticationProvider p=new DaoAuthenticationProvider();p.setUserDetailsService(users);p.setPasswordEncoder(encoder);return p;}
 @Bean SecurityFilterChain filterChain(HttpSecurity http,DaoAuthenticationProvider provider)throws Exception{
  http.authenticationProvider(provider).authorizeHttpRequests(a->a
   .requestMatchers("/","/about","/news/**","/admissions","/admissions/submit","/admissions/success","/track","/login","/css/**","/js/**","/images/**","/uploads/**","/error").permitAll()
   .requestMatchers("/admin/users/**","/admin/audit/**").hasRole("ADMIN")
   .requestMatchers("/admin/posts/**").hasAnyRole("ADMIN","REGISTRAR","CONTENT_EDITOR")
   .requestMatchers("/admin/admissions/**").hasAnyRole("ADMIN","REGISTRAR")
   .requestMatchers("/admin/**").hasAnyRole("ADMIN","REGISTRAR")
   .requestMatchers("/teacher/**").hasRole("TEACHER")
   .requestMatchers("/student/**").hasRole("STUDENT")
   .anyRequest().authenticated())
   .formLogin(f->f.loginPage("/login").defaultSuccessUrl("/portal",true).permitAll())
   .logout(l->l.logoutSuccessUrl("/").permitAll())
   .exceptionHandling(e->e.accessDeniedPage("/access-denied"));
  return http.build();
 }
}
