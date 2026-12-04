package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="audit_logs")
public class AuditLog {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long actorId; public String action; public String details; public Instant createdAt=Instant.now();
}
