package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface NotificationRepository extends JpaRepository<Notification,Long> { List<Notification> findByUserIdOrderByCreatedAtDesc(Long id); }
