package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="doctors")
public class Doctor {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@Column(unique=true) public Long userId; public Long departmentId; public String name; public String specialization; public String bio; public String email; public String phone; public boolean active=true;
}
