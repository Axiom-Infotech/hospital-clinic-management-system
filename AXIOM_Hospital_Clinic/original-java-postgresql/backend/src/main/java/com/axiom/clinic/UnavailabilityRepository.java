package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface UnavailabilityRepository extends JpaRepository<Unavailability,Long> { List<Unavailability> findByDoctorId(Long id); boolean existsByDoctorIdAndDate(Long id,java.time.LocalDate date); void deleteByDoctorId(Long id); }
