package com.axiom.clinic;
import jakarta.persistence.*;
import java.time.*;
import java.util.*;
@Entity @Table(name="users")
public class ClinicUser {
@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
@Column(nullable=false,unique=true) public String email;
@Column(nullable=false) public String passwordHash;
public String name; public String phone; public boolean active=true;
@ElementCollection(fetch=FetchType.EAGER) @CollectionTable(name="user_roles",joinColumns=@JoinColumn(name="user_id")) @Column(name="role_name") public Set<String> roles=new HashSet<>();
}
