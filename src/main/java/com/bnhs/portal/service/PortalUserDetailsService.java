package com.bnhs.portal.service;
import com.bnhs.portal.repository.PortalUserRepository; import org.springframework.security.core.userdetails.*; import org.springframework.stereotype.Service;
@Service public class PortalUserDetailsService implements UserDetailsService { private final PortalUserRepository users; public PortalUserDetailsService(PortalUserRepository r){users=r;} @Override public UserDetails loadUserByUsername(String username)throws UsernameNotFoundException{return users.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("Account not found"));} }
