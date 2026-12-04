package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="doctor_availability")
public class Availability {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
public Long doctorId; public int dayOfWeek; public LocalTime startTime; public LocalTime endTime; public LocalTime breakStart; public LocalTime breakEnd; public int durationMinutes;
}
