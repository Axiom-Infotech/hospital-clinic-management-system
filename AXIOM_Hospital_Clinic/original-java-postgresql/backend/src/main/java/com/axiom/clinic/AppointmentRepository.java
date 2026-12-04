package com.axiom.clinic;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.*;
public interface AppointmentRepository extends JpaRepository<Appointment,Long> { List<Appointment> findByDoctorIdAndDate(Long id,java.time.LocalDate date); }
