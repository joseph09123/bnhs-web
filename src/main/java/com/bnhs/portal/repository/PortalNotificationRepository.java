package com.bnhs.portal.repository;
import com.bnhs.portal.model.PortalNotification;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface PortalNotificationRepository extends JpaRepository<PortalNotification,Long>{List<PortalNotification> findByUserIdOrderByCreatedAtDesc(Long userId);long countByUserIdAndReadFalse(Long userId);}
