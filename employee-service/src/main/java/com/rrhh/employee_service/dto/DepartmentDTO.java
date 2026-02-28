package com.rrhh.employee_service.dto;

public record DepartmentDTO(
        Long id,
        String name,
        String location,
        String description
) {
}