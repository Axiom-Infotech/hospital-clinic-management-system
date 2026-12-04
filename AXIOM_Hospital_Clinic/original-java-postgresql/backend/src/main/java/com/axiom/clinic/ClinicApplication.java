package com.axiom.clinic;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
@SpringBootApplication(exclude=org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration.class)
public class ClinicApplication { public static void main(String[] args){SpringApplication.run(ClinicApplication.class,args);} }
