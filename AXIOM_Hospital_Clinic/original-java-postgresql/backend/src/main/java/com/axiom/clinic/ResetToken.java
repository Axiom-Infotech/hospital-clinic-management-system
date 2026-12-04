package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="password_reset_tokens")
public class ResetToken {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long userId; @Column(unique=true) public String tokenHash; public Instant expiresAt; public boolean used;
}
