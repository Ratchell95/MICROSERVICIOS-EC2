package com.rrhh.employee_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "app_user")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private String role;

    public AppUser() {}

    public Long getId()               { return id; }
    public void setId(Long id)        { this.id = id; }
    public String getUsername()       { return username; }
    public void setUsername(String v) { this.username = v; }
    public String getPassword()       { return password; }
    public void setPassword(String v) { this.password = v; }
    public String getRole()           { return role; }
    public void setRole(String v)     { this.role = v; }
}
