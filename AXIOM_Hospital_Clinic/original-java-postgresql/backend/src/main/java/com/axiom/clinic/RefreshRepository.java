package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface RefreshRepository extends JpaRepository<RefreshToken,Long> { @Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE) Optional<RefreshToken> findByTokenHash(String hash); List<RefreshToken> findByUserId(Long id); }
