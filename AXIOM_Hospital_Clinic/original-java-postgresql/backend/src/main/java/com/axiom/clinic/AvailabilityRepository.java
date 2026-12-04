package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface AvailabilityRepository extends JpaRepository<Availability,Long> { List<Availability> findByDoctorId(Long id); void deleteByDoctorId(Long id); }
