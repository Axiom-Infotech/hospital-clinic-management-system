package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface DoctorRepository extends JpaRepository<Doctor,Long> { Optional<Doctor> findByUserId(Long id);
@Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE) @Query("select d from Doctor d where d.id=:id") Optional<Doctor> lockById(@Param("id") Long id); }
