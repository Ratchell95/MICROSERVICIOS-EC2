package com.rrhh.department_service.model;

public record Department(
        Long id,
        String name,
        String location,
        String description
) {
}
