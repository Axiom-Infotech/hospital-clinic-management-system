package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface PatientRepository extends JpaRepository<Patient,Long> { Optional<Patient> findByUserId(Long id); }
