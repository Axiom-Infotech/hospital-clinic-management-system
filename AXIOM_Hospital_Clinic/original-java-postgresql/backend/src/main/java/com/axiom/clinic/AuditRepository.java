package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface AuditRepository extends JpaRepository<AuditLog,Long> {  }
