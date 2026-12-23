package com.bnhs.portal.repository;
import com.bnhs.portal.model.PortalUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface PortalUserRepository extends JpaRepository<PortalUser, Long> {
    Optional<PortalUser> findByUsername(String username);
    long countByRole(com.bnhs.portal.model.PortalRole role);
    Optional<PortalUser> findByStudentNumber(String studentNumber);
}
