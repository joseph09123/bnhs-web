package com.bnhs.portal.config;
import org.springframework.security.core.Authentication;import org.springframework.security.core.context.SecurityContextHolder;import org.springframework.web.bind.annotation.ControllerAdvice;import org.springframework.web.bind.annotation.ModelAttribute;
@ControllerAdvice public class GlobalModelAdvice {
 @ModelAttribute("isSystemAdmin") public boolean isSystemAdmin(){Authentication a=SecurityContextHolder.getContext().getAuthentication();return a!=null&&a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_ADMIN"));}
 @ModelAttribute("isRegistrar") public boolean isRegistrar(){Authentication a=SecurityContextHolder.getContext().getAuthentication();return a!=null&&a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_REGISTRAR"));}
 @ModelAttribute("isContentEditor") public boolean isContentEditor(){Authentication a=SecurityContextHolder.getContext().getAuthentication();return a!=null&&a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_CONTENT_EDITOR"));}
}
