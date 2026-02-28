package com.rrhh.employee_service.controller;

import com.rrhh.employee_service.dto.DepartmentDTO;
import com.rrhh.employee_service.dto.EmployeeFullDTO;
import com.rrhh.employee_service.feign.DepartmentFeign;
import com.rrhh.employee_service.model.Employee;
import com.rrhh.employee_service.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeRepository repository;
    private final DepartmentFeign departmentFeign;

    public EmployeeController(EmployeeRepository repository, DepartmentFeign departmentFeign) {
        this.repository = repository;
        this.departmentFeign = departmentFeign;
    }

    @GetMapping
    public List<Employee> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/full")
    public ResponseEntity<EmployeeFullDTO> getFullById(@PathVariable Long id) {
        return repository.findById(id)
                .map(employee -> {
                    // ✅ Ahora usa getters porque Employee es @Entity
                    DepartmentDTO dept = departmentFeign.getDepartmentById(employee.getDepartmentId());
                    EmployeeFullDTO full = new EmployeeFullDTO(
                            employee.getId(),
                            employee.getFirstName(),
                            employee.getLastName(),
                            employee.getEmail(),
                            employee.getPosition(),
                            dept.name(),
                            dept.location()
                    );
                    return ResponseEntity.ok(full);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/full")
    public List<EmployeeFullDTO> getAllFull() {
        var departments = departmentFeign.getAllDepartments();

        return repository.findAll().stream()
                .map(employee -> {
                    // ✅ Ahora usa getters porque Employee es @Entity
                    DepartmentDTO dept = departments.stream()
                            .filter(d -> d.id().equals(employee.getDepartmentId()))
                            .findFirst()
                            .orElse(new DepartmentDTO(null, "Sin departamento", "-", "-"));

                    return new EmployeeFullDTO(
                            employee.getId(),
                            employee.getFirstName(),
                            employee.getLastName(),
                            employee.getEmail(),
                            employee.getPosition(),
                            dept.name(),
                            dept.location()
                    );
                })
                .toList();
    }

    @GetMapping("/by-department/{departmentId}")
    public ResponseEntity<Object> getByDepartment(@PathVariable Long departmentId) {
        DepartmentDTO dept = departmentFeign.getDepartmentById(departmentId);
        List<Employee> employees = repository.findByDepartmentId(departmentId);

        return ResponseEntity.ok(new Object() {
            public final String department   = dept.name();
            public final String location     = dept.location();
            public final List<Employee> data = employees;
        });
    }
}