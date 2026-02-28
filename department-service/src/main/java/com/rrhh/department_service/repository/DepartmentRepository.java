package com.rrhh.department_service.repository;

import com.rrhh.department_service.model.Department;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class DepartmentRepository {

    private final List<Department> departments = new ArrayList<>(List.of(
            new Department(1L, "Recursos Humanos",   "Piso 1", "Gestión del personal y contrataciones"),
            new Department(2L, "Tecnología",         "Piso 3", "Desarrollo de software y sistemas"),
            new Department(3L, "Finanzas",           "Piso 2", "Gestión contable y presupuestos"),
            new Department(4L, "Marketing",          "Piso 4", "Estrategia de marca y comunicación")
    ));

    public List<Department> findAll() {
        return departments;
    }

    public Optional<Department> findById(Long id) {
        return departments.stream()
                .filter(d -> d.id().equals(id))
                .findFirst();
    }
}
