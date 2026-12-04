package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="notifications")
public class Notification {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long userId; public String message; public boolean isRead; public Instant createdAt=Instant.now();
}
