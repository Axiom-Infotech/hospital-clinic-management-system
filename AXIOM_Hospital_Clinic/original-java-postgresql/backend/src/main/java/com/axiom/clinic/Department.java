package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="departments")
public class Department {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@Column(unique=true) public String name; public String description; public boolean active=true;
}
