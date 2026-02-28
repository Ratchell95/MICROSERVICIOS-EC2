package com.rrhh.employee_service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private String email;
    private String position;

    @Column(name = "department_id")
    private Long departmentId;

    public Employee() {}

    public Employee(Long id, String firstName, String lastName,
                    String email, String position, Long departmentId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.position = position;
        this.departmentId = departmentId;
    }

    public Long getId()             { return id; }
    public void setId(Long id)      { this.id = id; }
    public String getFirstName()    { return firstName; }
    public void setFirstName(String v) { this.firstName = v; }
    public String getLastName()     { return lastName; }
    public void setLastName(String v)  { this.lastName = v; }
    public String getEmail()        { return email; }
    public void setEmail(String v)  { this.email = v; }
    public String getPosition()     { return position; }
    public void setPosition(String v)  { this.position = v; }
    public Long getDepartmentId()   { return departmentId; }
    public void setDepartmentId(Long v){ this.departmentId = v; }
}