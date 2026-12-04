package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface UserRepository extends JpaRepository<ClinicUser,Long> { Optional<ClinicUser> findByEmailIgnoreCase(String email); }
