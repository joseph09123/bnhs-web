package com.bnhs.portal.repository;
import com.bnhs.portal.model.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    java.util.List<AuditLog> findAllByOrderByCreatedAtDesc();
}
