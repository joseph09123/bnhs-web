package com.bnhs.portal.service;
import com.bnhs.portal.model.AuditLog; import com.bnhs.portal.repository.AuditLogRepository; import org.springframework.stereotype.Service;
@Service public class AuditService { private final AuditLogRepository repo; public AuditService(AuditLogRepository r){repo=r;} public void record(String actor,String action,String type,Long id,String details){ AuditLog a=new AuditLog(); a.actor=actor; a.action=action; a.entityType=type; a.entityId=id; a.details=details; repo.save(a); } }
