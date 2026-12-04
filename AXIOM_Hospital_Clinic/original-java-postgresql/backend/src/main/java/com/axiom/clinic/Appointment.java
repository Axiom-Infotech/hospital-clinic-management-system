package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="appointments")
public class Appointment {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long patientId; public Long doctorId; public LocalDate date; public LocalTime startTime; public LocalTime endTime; public String status="PENDING"; public String reason; public String notes; public Instant createdAt=Instant.now(); @Version public Long version;
}
