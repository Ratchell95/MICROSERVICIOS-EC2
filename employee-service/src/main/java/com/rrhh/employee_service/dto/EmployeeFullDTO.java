package com.rrhh.employee_service.dto;

public record EmployeeFullDTO(
        Long id,
        String firstName,
        String lastName,
        String email,
        String position,
        String departmentName,
        String departmentLocation
) {
}
