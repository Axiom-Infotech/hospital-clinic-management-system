package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="doctor_unavailability")
public class Unavailability {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long doctorId; public LocalDate date;
}
