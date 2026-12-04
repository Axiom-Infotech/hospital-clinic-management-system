package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="patients")
public class Patient {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@Column(unique=true) public Long userId; public String name; public String email; public String phone; public boolean active=true;
}
