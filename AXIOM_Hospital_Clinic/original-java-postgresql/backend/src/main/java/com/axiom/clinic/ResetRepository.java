package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface ResetRepository extends JpaRepository<ResetToken,Long> { @Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE) Optional<ResetToken> findByTokenHash(String hash); }
